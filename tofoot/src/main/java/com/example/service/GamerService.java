package com.example.service;

import com.example.Gamer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class GamerService {

    private final Map<Long, Gamer> repository = new ConcurrentHashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger();

    public List<Gamer> findAll() {
        return new ArrayList<>(repository.values());
    }

    public Gamer findById(Long id) {
        return repository.get(id);
    }

    public Gamer save(Gamer gamer) {
        if (gamer.getId() == null) {
            gamer.setId(idGenerator.incrementAndGet());
        }
        repository.put(gamer.getId().longValue(), gamer);
        return gamer;
    }

    public void deleteById(Long id) {
        repository.remove(id);
    }
}