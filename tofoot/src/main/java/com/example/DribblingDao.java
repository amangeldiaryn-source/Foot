package com.example;

import java.sql.*;

public class DribblingDao {
    private Connection connection;

    public DribblingDao(Connection connection) {
        this.connection = connection;
    }

    // Метод для сохранения навыков дриблинга в базу данных
    public void save(Dribbling dribbling) throws SQLException {
        String sql = "INSERT INTO dribbling (gamer_id, agility, balance, reactions, ball_control, dribbling, composure) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, dribbling.getGamerId());
            statement.setInt(2, dribbling.getAgility());
            statement.setInt(3, dribbling.getBalance());
            statement.setInt(4, dribbling.getReactions());
            statement.setInt(5, dribbling.getBallControl());
            statement.setInt(6, dribbling.getDribbling());
            statement.setInt(7, dribbling.getComposure());
            statement.executeUpdate();
        }
    }

    // Метод для получения навыков дриблинга по ID игрока
    public Dribbling findByGamerId(int gamerId) throws SQLException {
        String sql = "SELECT * FROM dribbling WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gamerId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Dribbling dribbling = new Dribbling();
                dribbling.setIdDribbling(resultSet.getInt("id_dribbling"));
                dribbling.setGamerId(resultSet.getInt("gamer_id"));
                dribbling.setAgility(resultSet.getInt("agility"));
                dribbling.setBalance(resultSet.getInt("balance"));
                dribbling.setReactions(resultSet.getInt("reactions"));
                dribbling.setBallControl(resultSet.getInt("ball_control"));
                dribbling.setDribbling(resultSet.getInt("dribbling"));
                dribbling.setComposure(resultSet.getInt("composure"));
                dribbling.setAverage(resultSet.getDouble("average"));
                return dribbling;
            }
        }
        return null;
    }

    // Метод для обновления навыков дриблинга
    public void update(Dribbling dribbling) throws SQLException {
        String sql = "UPDATE dribbling SET agility = ?, balance = ?, reactions = ?, ball_control = ?, dribbling = ?, composure = ?, average = ? WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, dribbling.getAgility());
            statement.setInt(2, dribbling.getBalance());
            statement.setInt(3, dribbling.getReactions());
            statement.setInt(4, dribbling.getBallControl());
            statement.setInt(5, dribbling.getDribbling());
            statement.setInt(6, dribbling.getComposure());
            statement.setDouble(7, dribbling.getAverage());
            statement.setInt(8, dribbling.getGamerId());
            statement.executeUpdate();
        }
    }


    // Метод для удаления навыков дриблинга по ID игрока
    public void deleteByGamerId(int gamerId) throws SQLException {
        String sql = "DELETE FROM dribbling WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gamerId);
            statement.executeUpdate();
        }
    }
}
