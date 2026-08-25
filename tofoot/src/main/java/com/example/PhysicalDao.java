package com.example;
import java.sql.*;

public class PhysicalDao {
    private Connection connection;

    public PhysicalDao(Connection connection) {
        this.connection = connection;
    }

    // Метод для сохранения характеристик физики в базе данных
    public void save(Physical physical) {
        String sql = "INSERT INTO physical (gamer_id, jumping, stamina, strength, aggression, average) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, physical.getGamerId());
            statement.setInt(2, physical.getJumping());
            statement.setInt(3, physical.getStamina());
            statement.setInt(4, physical.getStrength());
            statement.setInt(5, physical.getAggression());
            statement.setDouble(6, physical.getAverage());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Метод для получения характеристик физики по ID игрока
    public Physical findByGamerId(int gamerId) {
        String sql = "SELECT * FROM physical WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gamerId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Physical physical = new Physical();
                physical.setIdPhysical(resultSet.getInt("id_physical"));
                physical.setGamerId(resultSet.getInt("gamer_id"));
                physical.setJumping(resultSet.getInt("jumping"));
                physical.setStamina(resultSet.getInt("stamina"));
                physical.setStrength(resultSet.getInt("strength"));
                physical.setAggression(resultSet.getInt("aggression"));
                physical.setAverage(resultSet.getDouble("average"));
                return physical;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Метод для обновления характеристик физики
    public void update(Physical physical) {
        String sql = "UPDATE physical SET jumping = ?, stamina = ?, strength = ?, aggression = ?, average = ? WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, physical.getJumping());
            statement.setInt(2, physical.getStamina());
            statement.setInt(3, physical.getStrength());
            statement.setInt(4, physical.getAggression());
            statement.setDouble(5, physical.getAverage());
            statement.setInt(6, physical.getGamerId());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Метод для удаления характеристик физики по ID игрока
    public void deleteByGamerId(int gamerId) {
        String sql = "DELETE FROM physical WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gamerId);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
}