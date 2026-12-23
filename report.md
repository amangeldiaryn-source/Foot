# Lab 1: RPC Implementation

**Astana IT University**  
**Course:** Concurrent and Distributed Computing  
**Student:** [Aryn Amangeldi]  
**Group:** MCS-2502  
**Submission:** Individual

## Task 0 — Environment setup

I configured Docker in WSL Ubuntu on Windows and initialized the laboratory using the provided image `ghcr.io/bakha611/cdc-lab1:v2`. I started two containers using `docker compose up -d`. Node A acted as the client and node B as the server.

The connectivity test `ping -c 2 node-b` returned two replies with 0% packet loss and an average round-trip time of 0.259 ms.

## Task 1 — XML-RPC

I started `xmlrpc_server.py` on node B and used `xmlrpc_client.py node-b` on node A. The server log confirmed calls to `add(2, 3)` and `add('hello ', 'world')`.

**Q1.** When the client calls `proxy.add(2, 3)`, the proxy performs marshalling: it converts the method name and integer arguments into an XML request. The request is sent over HTTP. The server performs unmarshalling, executes the registered function and marshals the result into an XML response. The client unmarshals the response and returns the integer 5 to the caller.

## Task 2 — Custom RPC implementation

I implemented the client stub `RpcClient.call()` and server skeleton `RpcServer._dispatch()` in `rpc_lib.py`. Each call opens a TCP connection, sends a JSON line containing a unique request ID, method name and parameters, and reads a JSON response. The server looks up the registered function, executes it and returns either a result or an error.

The basic test returned `add(2, 3) = 5`, stored and retrieved `Astana`, and correctly raised `RpcError` for the unregistered `withdraw` method. All 10 deposits succeeded, increasing the balance by 1000.

**Q2.** Marshalling and unmarshalling occur in the following statements in `rpc_lib.py`:

| Location | Operation | Statement |
|---|---|---|
| Client, `call()` | Marshalling | `f.write(json.dumps(req) + "\n")` |
| Server, `_handle()` | Unmarshalling | `req = json.loads(line)` |
| Server, `_handle()` | Marshalling | `f.write(json.dumps(reply) + "\n")` |
| Client, `call()` | Unmarshalling | `reply = json.loads(line)` |

## Task 3 — Timeouts and retries

I implemented retries using the same request ID for every attempt. The client catches `OSError` and uses exponential backoff capped at two seconds. With jitter enabled, it waits for a random duration between zero and the current backoff limit. If all attempts fail, it raises `RpcTimeout`.

The server was configured with `--delay 3 --drop 0.3`.

| Retries | Succeeded | Gave up | Actual increase | Client-reported increase |
|---:|---:|---:|---:|---:|
| 0 | 6 | 4 | 1000 | 600 |
| 3 | 8 | 2 | 2400 | 800 |

**Q3.** A deposit can execute successfully on the server while its response is delayed or lost. The client times out and sends the same request again. Without deduplication, the server executes it again, increasing the balance twice. Retries provide at-least-once-style execution semantics, although bounded retries cannot guarantee delivery. The operation `put("city", "Astana")` is idempotent because repeating it produces the same stored value. A deposit is not idempotent because every execution changes the balance.

## Task 4 — Request deduplication

I added a lookup in `self.done` before executing a request and stored the reply after execution. Both operations take place under `self.lock`. If the same request ID arrives again, the server returns the cached reply instead of executing the function again.

Server: `python3 server.py --delay 3 --drop 0.3 --dedup`

Client: `python3 client.py node-b --retries 3`

All 10 deposits succeeded. The actual and client-reported balance increases were both 1000. The server log showed duplicate requests being handled without repeating the deposit.

![Figure 1. Task 4 — deduplication and client balance]<img width="1917" height="1077" alt="image" src="https://github.com/user-attachments/assets/22bde43d-b01a-40e8-93ad-0ab77cac5269" />


**Q4.** In this experiment, the balance increase of exactly 1000 confirms that all ten deposits were applied once. In general, a client reporting "gave up" only means that it did not receive a successful reply before exhausting its attempts. It cannot determine from the timeout alone whether the operation was executed.

## Task 5 — Server crash and restart

I started the server with `--dedup --delay 1` and the client with `--retries 10 --n 20`. I stopped the server using Ctrl+C when its balance reached 600 and restarted it while the client was still running.

| Metric | Result |
|---|---:|
| Requested deposits | 20 |
| Successful calls | 19 |
| Calls that gave up | 1 |
| Balance before crash | 600 |
| Final server balance | 1400 |
| Client-reported increase | 1900 |

![Figure 2. Task 5 — server crash, restart and final client balance]<img width="1917" height="1077" alt="image" src="https://github.com/user-attachments/assets/997637dd-3ab4-44c3-99f5-d4d21253e601" />


**Q5.** The server stores both its bank state (`self.state`) and completed request table (`self.done`) in memory. Restarting the process loses both. In my experiment, the six deposits executed before the crash were lost, and one call exhausted its retries. To preserve correctness, both the bank state and the deduplication records must survive the crash and be updated consistently.

## Task 6 — Load testing

I measured throughput (successful calls per second) and p99 latency (the 99th percentile of measured call latency) using `loadtest.py`. The server ran with `--quiet` to avoid logging overhead.

### Steps A and B — Throughput and latency

- A: plain server, 2000 requests per test.
- B1: `--work 0.01`, 300 requests per test, work inside the lock.
- B2: `--delay 0.1`, 600 requests per test, random response delay outside the lock.

| Threads | A calls/s | A p99 ms | B1 calls/s | B1 p99 ms | B2 calls/s | B2 p99 ms |
|---:|---:|---:|---:|---:|---:|---:|
| 1 | 1205 | 1.2 | 83 | 13.8 | 18 | 100.6 |
| 4 | 2795 | 2.1 | 97 | 42.2 | 74 | 101.3 |
| 16 | 2622 | 7.5 | 97 | 166.3 | 305 | 99.9 |
| 64 | 2540 | 29.2 | 97 | 665.1 | 1032 | 100.4 |

All requests succeeded in these tests. For A at four threads, the first of two nearly identical runs was used in the table.

In A, throughput peaked at four threads, while additional concurrency increased latency. In B1, the lock serialized the 10 ms operation, limiting theoretical throughput to 100 calls/s. Measured throughput stabilized at 97 calls/s, while p99 increased to 665.1 ms. In B2, the response delay occurred outside the lock, allowing concurrent waiting. Throughput increased from 18 to 1032 calls/s while p99 remained near 100 ms.

### Step C — Retries under overload

The server ran with `--quiet --work 0.01`, without deduplication. Each test used 64 threads, 500 requests and a 0.5-second timeout.

| Metric | No retries | 3 retries, jitter | No jitter 1 | No jitter 2 |
|---|---:|---:|---:|---:|
| Time (s) | 4.04 | 14.21 | 10.86 | 11.08 |
| Calls/s | 13 | 30 | 43 | 42 |
| p99 (ms) | 496.8 | 3160.4 | 3516.9 | 3548.1 |
| Succeeded | 51 | 423 | 469 | 469 |
| Gave up | 449 | 77 | 31 | 31 |
| Applied deposits | 500 | 1344 | 1047 | 1051 |
| Extra deposits | 0 | 844 | 547 | 551 |

![Figure 3. Task 6 Step C — overload with three retries]![alt text]<img width="1917" height="1077" alt="image" src="https://github.com/user-attachments/assets/601d796c-9fc7-444a-8ff6-50e469b8e0de" />



**Q6(a).** Without retries, 449 calls timed out, but the server still processed all 500 deposits because a client timeout does not cancel server-side execution. With retries, 423 calls received successful replies, but the server executed 1344 deposits. Each extra deposit consumed at least 10 ms of serialized work inside the lock, so the 844 extra deposits added at least 8.44 seconds of lock-held work.

**Q6(b).** Before testing, I expected jitter to spread retry attempts over time, but I did not assume that it would necessarily reduce extra deposits. The results showed 844 extra deposits with jitter, compared with 547 and 551 without jitter. Full jitter can produce shorter waits than fixed backoff, which may increase pressure on a continuously overloaded server. This is a possible explanation, not a proven cause. The small number of runs is insufficient to establish a general performance advantage. When many clients fail simultaneously, such as after a server restart, jitter helps prevent them from retrying at the same moment and creating another load spike.

**Q6(c).** For correctness, use request-ID deduplication to prevent repeated deposits. For load protection, use admission control or rate limiting to restrict incoming work to the server's capacity.

## Task 7 — Optional extension (not implemented)

I did not implement the optional persistence extension because this is an individual submission. The following answer is theoretical.

**Q7(a).** Writing the state to a temporary file and then replacing the original with `os.replace()` avoids exposing a partially written JSON file. Atomic replacement alone does not guarantee durability after a power failure; appropriate synchronization to storage is also needed.

**Q7(b).** A crash after executing a function but before durably recording its result can leave the operation's outcome uncertain. In this in-memory bank, an uncommitted change is lost on restart; for an external durable side effect, retrying could repeat that effect. A real system should atomically commit the business-state change and the request ID/result in a durable transaction, or use an equivalent idempotent protocol for external effects.

## Conclusion

This laboratory demonstrated how RPC hides network communication behind ordinary function calls. The experiments showed that timeouts do not prove that an operation failed, retries can repeat non-idempotent operations, and request deduplication prevents repeated execution while the server retains its state. Load testing also showed that work inside a shared lock limits scalability, while waiting outside the lock allows concurrent requests to make progress.

## Reference

Course handout: *Lab 1: RPC Implementation*, Concurrent and Distributed Computing.
