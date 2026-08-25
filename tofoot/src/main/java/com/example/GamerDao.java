package com.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GamerDao {

    // 1. Сохранение нового игрока в базу данных
    public void save(Gamer gamer) {
        String sql = "INSERT INTO gamers (name, overall_rating, potential, age, height, club) " +
                     "VALUES (?, ?, ?, ?, ?, ?) RETURNING id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, gamer.getName());
            stmt.setInt(2, gamer.getOverallRating());
            stmt.setInt(3, gamer.getPotential());
            stmt.setInt(4, gamer.getAge());
            stmt.setInt(5, gamer.getHeight());
            stmt.setString(6, gamer.getClub());

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                // Присваиваем объекту сгенерированный базой ID
                gamer.setId(rs.getInt("id"));
                System.out.println("Игрок " + gamer.getName() + " успешно сохранен с ID = " + gamer.getId());
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при сохранении игрока: " + e.getMessage());
        }
    }

    // 2. Получение списка всех игроков
    public List<Gamer> findAll() {
        List<Gamer> gamers = new ArrayList<>();
        String sql = "SELECT * FROM gamers";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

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

        } catch (SQLException e) {
            System.err.println("Ошибка при получении списка игроков: " + e.getMessage());
        }

        return gamers;
    }

    // 3. Получение игрока по ID
    public Gamer findById(int id) {
        String sql = "SELECT * FROM gamers WHERE id = ?";
        Gamer gamer = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                gamer = new Gamer();
                gamer.setId(rs.getInt("id"));
                gamer.setName(rs.getString("name"));
                gamer.setOverallRating(rs.getInt("overall_rating"));
                gamer.setPotential(rs.getInt("potential"));
                gamer.setAge(rs.getInt("age"));
                gamer.setHeight(rs.getInt("height"));
                gamer.setClub(rs.getString("club"));
                gamer.setCreatedAt(rs.getTimestamp("created_at"));
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при получении игрока по ID: " + e.getMessage());
        }

        return gamer;
    }

    // 4. Обновление информации об игроке
    public void update(Gamer gamer) {
        String sql = "UPDATE gamers SET name = ?, overall_rating = ?, potential = ?, age = ?, height = ?, club = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, gamer.getName());
            stmt.setInt(2, gamer.getOverallRating());
            stmt.setInt(3, gamer.getPotential());
            stmt.setInt(4, gamer.getAge());
            stmt.setInt(5, gamer.getHeight());
            stmt.setString(6, gamer.getClub());
            stmt.setInt(7, gamer.getId());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Информация об игроке с ID = " + gamer.getId() + " успешно обновлена.");
            } else {
                System.out.println("Игрок с ID = " + gamer.getId() + " не найден.");
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при обновлении информации об игроке: " + e.getMessage());
        }
    }
}