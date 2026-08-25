package com.example;

import java.sql.*;

public class ShootingDao {

    private final Connection connection;

    public ShootingDao(Connection connection) {
        this.connection = connection;
    }

    // 1. Сохранение характеристик ударом для игрока
    public void save(Shooting shooting) {
        String sql = "INSERT INTO shooting (gamer_id, finishing, shot_power, long_shots, volleys, penalties, positioning, average) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?) RETURNING id_shooting";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, shooting.getGamerId());
            stmt.setInt(2, shooting.getFinishing());
            stmt.setInt(3, shooting.getShotPower());
            stmt.setInt(4, shooting.getLongShots());
            stmt.setInt(5, shooting.getVolley());
            stmt.setInt(6, shooting.getPenalties());
            stmt.setInt(7, shooting.getPositioning());
            stmt.setDouble(8, shooting.getAverage());

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                shooting.setIdShooting(rs.getInt("id_shooting"));
                System.out.println("Навыки стрельбы успешно сохранены для Gamer ID = " + shooting.getGamerId());
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при сохранении навыков стрельбы: " + e.getMessage());
        }
    }

    // 2. Получение характеристик ударом по ID игрока
    public Shooting findByGamerId(int gamerId) {
        String sql = "SELECT * FROM shooting WHERE gamer_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, gamerId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Shooting shooting = new Shooting();
                shooting.setIdShooting(rs.getInt("id_shooting"));
                shooting.setGamerId(rs.getInt("gamer_id"));
                shooting.setFinishing(rs.getInt("finishing"));
                shooting.setShotPower(rs.getInt("shot_power"));
                shooting.setLongShots(rs.getInt("long_shots"));
                shooting.setVolley(rs.getInt("volleys"));
                shooting.setPenalties(rs.getInt("penalties"));
                shooting.setPositioning(rs.getInt("positioning"));
                shooting.setAverage(rs.getDouble("average"));
                return shooting;
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при получении навыков ударом: " + e.getMessage());
        }
        return null;
    }
    
    // 3. Обновление характеристик ударом для игрока
    public void update(Shooting shooting) {
        String sql = "UPDATE shooting SET finishing = ?, shot_power = ?, long_shots = ?, volleys = ?, penalties = ?, positioning = ?, average = ? WHERE gamer_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, shooting.getFinishing());
            stmt.setInt(2, shooting.getShotPower());
            stmt.setInt(3, shooting.getLongShots());
            stmt.setInt(4, shooting.getVolley());
            stmt.setInt(5, shooting.getPenalties());
            stmt.setInt(6, shooting.getPositioning());
            stmt.setDouble(7, shooting.getAverage());
            stmt.setInt(8, shooting.getGamerId());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Навыки стрельбы успешно обновлены для Gamer ID = " + shooting.getGamerId());
            } else {
                System.out.println("Навыки стрельбы не найдены для Gamer ID = " + shooting.getGamerId());
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при обновлении навыков ударом: " + e.getMessage());
        }
    }


    // 4. Удаление характеристик ударом по ID игрока
    public void deleteByGamerId(int gamerId) {
        String sql = "DELETE FROM shooting WHERE gamer_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, gamerId);
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Навыки стрельбы успешно удалены для Gamer ID = " + gamerId);
            } else {
                System.out.println("Навыки стрельбы не найдены для Gamer ID = " + gamerId);
            }

        } catch (SQLException e) {
            System.err.println("Ошибка при удалении навыков ударом: " + e.getMessage());
        }
    }
}
