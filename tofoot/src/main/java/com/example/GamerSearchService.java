package com.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GamerSearchService {

    // Класс-критерий для передачи параметров фильтрации
    public static class Criteria {
        private String name;
        private String club;
        private Integer minRating;
        private Integer maxRating;
        private Integer minAge;
        private Integer maxAge;
        private Double minPaceAverage; // Фильтр по средней скорости

        // Геттеры и сеттеры для критериев
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getClub() { return club; }
        public void setClub(String club) { this.club = club; }

        public Integer getMinRating() { return minRating; }
        public void setMinRating(Integer minRating) { this.minRating = minRating; }

        public Integer getMaxRating() { return maxRating; }
        public void setMaxRating(Integer maxRating) { this.maxRating = maxRating; }

        public Integer getMinAge() { return minAge; }
        public void setMinAge(Integer minAge) { this.minAge = minAge; }

        public Integer getMaxAge() { return maxAge; }
        public void setMaxAge(Integer maxAge) { this.maxAge = maxAge; }

        public Double getMinPaceAverage() { return minPaceAverage; }
        public void setMinPaceAverage(Double minPaceAverage) { this.minPaceAverage = minPaceAverage; }
    }

    /**
     * Динамический поиск игроков в PostgreSQL на основе поданных критериев
     */
    public List<Gamer> search(Criteria criteria) {
        List<Gamer> gamers = new ArrayList<>();
        
        // Формируем базовый SQL-запрос с возможностью подключения таблицы pace, 
        // если задан фильтр по скорости
        StringBuilder sql = new StringBuilder(
            "SELECT g.* FROM gamers g " +
            "LEFT JOIN pace p ON g.id = p.gamer_id " +
            "WHERE 1=1"
        );
        
        List<Object> params = new ArrayList<>();

        // 1. Поиск по имени (регистронезависимый частичный совпад)
        if (criteria.getName() != null && !criteria.getName().trim().isEmpty()) {
            sql.append(" AND LOWER(g.name) LIKE ?");
            params.add("%" + criteria.getName().trim().toLowerCase() + "%");
        }

        // 2. Поиск по клубу
        if (criteria.getClub() != null && !criteria.getClub().trim().isEmpty()) {
            sql.append(" AND LOWER(g.club) = ?");
            params.add(criteria.getClub().trim().toLowerCase());
        }

        // 3. Диапазон общего рейтинга (overall_rating)
        if (criteria.getMinRating() != null) {
            sql.append(" AND g.overall_rating >= ?");
            params.add(criteria.getMinRating());
        }
        if (criteria.getMaxRating() != null) {
            sql.append(" AND g.overall_rating <= ?");
            params.add(criteria.getMaxRating());
        }

        // 4. Диапазон возраста
        if (criteria.getMinAge() != null) {
            sql.append(" AND g.age >= ?");
            params.add(criteria.getMinAge());
        }
        if (criteria.getMaxAge() != null) {
            sql.append(" AND g.age <= ?");
            params.add(criteria.getMaxAge());
        }

        // 5. Фильтр по минимальному среднему показателю скорости
        if (criteria.getMinPaceAverage() != null) {
            sql.append(" AND p.average >= ?");
            params.add(criteria.getMinPaceAverage());
        }

        sql.append(" ORDER BY g.overall_rating DESC");

        // Выполняем запрос через стандартный JDBC и ваше подключение
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            // Динамически заполняем параметры PreparedStatement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Gamer gamer = new Gamer();
                    gamer.setId(rs.getInt("id"));
                    gamer.setName(rs.getString("name"));
                    gamer.setOverallRating(rs.getInt("overall_rating"));
                    gamer.setPotential(rs.getInt("potential"));
                    gamer.setAge(rs.getInt("age"));
                    gamer.setHeight(rs.getInt("height"));
                    gamer.setClub(rs.getString("club"));
                    gamer.setCreatedAt(rs.getTimestamp("created_at"));

                    gamers.add(gamer);
                }
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при выполнении поиска игроков: " + e.getMessage());
        }

        return gamers;
    }
}