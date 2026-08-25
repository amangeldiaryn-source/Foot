package com.example;

import java.sql.*;

public class PassingDao {


    private Connection connection;

    public PassingDao(Connection connection) {
        this.connection = connection;
    }

    // Метод для сохранения навыков паса в базу данных
    public void createPassing(Passing passing) throws SQLException {
        String sql = "INSERT INTO passing (gamer_id, vision, crossing, short_passing, long_passing, curve, average) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setInt(1, passing.getGamerId());
            statement.setInt(2, passing.getVision());
            statement.setInt(3, passing.getCrossing());
            statement.setInt(4, passing.getShortPassing());
            statement.setInt(5, passing.getLongPassing());
            statement.setInt(6, passing.getCurve());
            statement.setDouble(7, passing.getAverage());
            statement.executeUpdate();
        }
    }

    // Метод для получения навыков паса по ID игрока
    public Passing findByGamerId(int gamerId) throws SQLException {
        String sql = "SELECT * FROM passing WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gamerId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Passing passing = new Passing();
                passing.setIdPassing(resultSet.getInt("id_passing"));
                passing.setGamerId(resultSet.getInt("gamer_id"));
                passing.setVision(resultSet.getInt("vision"));
                passing.setCrossing(resultSet.getInt("crossing"));
                passing.setShortPassing(resultSet.getInt("short_passing"));
                passing.setLongPassing(resultSet.getInt("long_passing"));
                passing.setCurve(resultSet.getInt("curve"));
                passing.setAverage(resultSet.getDouble("average"));
                return passing;
            }
        }
        throw new SQLException("Passing not found for gamer ID: " + gamerId);
    }

    // Метод для обновления навыков паса
    public void updatePassing(Passing passing) throws SQLException {
        String sql = "UPDATE passing SET vision = ?, crossing = ?, short_passing = ?, long_passing = ?, curve = ?, average = ? WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, passing.getVision());
            statement.setInt(2, passing.getCrossing());
            statement.setInt(3, passing.getShortPassing());
            statement.setInt(4, passing.getLongPassing());
            statement.setInt(5, passing.getCurve());
            statement.setDouble(6, passing.getAverage());
            statement.setInt(7, passing.getGamerId());
            statement.executeUpdate();
        }
    }

    // Метод для удаления навыков паса по ID игрока
    public void deletePassing(int gamerId) throws SQLException {
        String sql = "DELETE FROM passing WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gamerId);
            statement.executeUpdate();
        }
    }
}