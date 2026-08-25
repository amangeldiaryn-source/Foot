package com.example;
import java.sql.*;
public class DefendingDao {
    private Connection connection;

    public DefendingDao(Connection connection) {
        this.connection = connection;
    }

    // Метод для сохранения характеристик защиты в базе данных
    public void save(Defending defending) {
        String sql = "INSERT INTO defending (gamer_id, interceptions, heading_accuracy, defensive_awareness, standing_tackle, sliding_tackle) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, defending.getGamerId());
            statement.setInt(2, defending.getInterceptions());
            statement.setInt(3, defending.getHeadingAccuracy());
            statement.setInt(4, defending.getDefensiveAwareness());
            statement.setInt(5, defending.getStandingTackle());
            statement.setInt(6, defending.getSlidingTackle());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Метод для получения характеристик защиты по ID игрока
    public Defending findByGamerId(int gamerId) {
        String sql = "SELECT * FROM defending WHERE gamer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gamerId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Defending defending = new Defending();
                defending.setIdDefending(resultSet.getInt("id_defending"));
                defending.setGamerId(resultSet.getInt("gamer_id"));
                defending.setInterceptions(resultSet.getInt("interceptions"));
                defending.setHeadingAccuracy(resultSet.getInt("heading_accuracy"));
                defending.setDefensiveAwareness(resultSet.getInt("defensive_awareness"));
                defending.setStandingTackle(resultSet.getInt("standing_tackle"));
                defending.setSlidingTackle(resultSet.getInt("sliding_tackle"));
                defending.setAverage(resultSet.getDouble("average"));
                return defending;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
