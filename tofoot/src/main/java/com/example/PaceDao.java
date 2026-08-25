package com.example;

import java.sql.*;

public class PaceDao {

    private Connection connection;

    public PaceDao(Connection connection) {
        this.connection = connection;
    }

    // Метод для сохранения навыков скорости в базу данных
    public void createPace(Pace pace) throws SQLException {
        String sql = "INSERT INTO pace (gamer_id, acceleration, sprint_speed, average) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setInt(1, pace.getGamerId());
            statement.setInt(2, pace.getAcceleration());
            statement.setInt(3, pace.getSprintSpeed());
            statement.setDouble(4, pace.getAverage());
            statement.executeUpdate();
        }
    }

    // Метод для получения навыков скорости по ID игрока
    public Pace getPaceByGamerId(int gamerId) throws SQLException {
        String sql = "SELECT * FROM pace WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gamerId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Pace pace = new Pace();
                pace.setIdPace(resultSet.getInt("id_pace"));
                pace.setGamerId(resultSet.getInt("gamer_id"));
                pace.setAcceleration(resultSet.getInt("acceleration"));
                pace.setSprintSpeed(resultSet.getInt("sprint_speed"));
                pace.setAverage(resultSet.getDouble("average"));
                return pace;
            }
        }
        return null;
    }


    // Метод для обновления навыков скорости
    public void updatePace(Pace pace) throws SQLException {
        String sql = "UPDATE pace SET acceleration = ?, sprint_speed = ?, average = ? WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, pace.getAcceleration());
            statement.setInt(2, pace.getSprintSpeed());
            statement.setDouble(3, pace.getAverage());
            statement.setInt(4, pace.getGamerId());
            statement.executeUpdate();
        }
    }

    // Метод для удаления навыков скорости по ID игрока
    public void deletePace(int gamerId) throws SQLException {
        String sql = "DELETE FROM pace WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gamerId);
            statement.executeUpdate();
            
        }
    }

    
}
