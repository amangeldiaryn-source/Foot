package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
        
        System.out.println("\n----------------------------------------------------------");
        System.out.println("Сервер успешно запущен!");
        System.out.println("Редактор игроков: http://localhost:8080/player");
        System.out.println("Сравнение игроков: http://localhost:8080/compare");
        System.out.println("----------------------------------------------------------\n");
    }
}