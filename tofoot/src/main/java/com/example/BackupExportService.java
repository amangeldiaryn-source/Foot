package com.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class BackupExportService {

    private final GamerDao gamerDao;

    public BackupExportService() {
        this.gamerDao = new GamerDao();
    }

    /**
     * Формирует JSON-строку со всеми игроками и их характеристиками из БД.
     * Возвращаемую строку можно отправлять клиенту или сохранять в файл.
     */
    public String exportBackupJson() {
        List<GamerBackupDto> backupList = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection()) {
            PaceDao paceDao = new PaceDao(conn);
            DefendingDao defenseDao = new DefendingDao(conn);
            ShootingDao shootingDao = new ShootingDao(conn);
            PassingDao passingDao = new PassingDao(conn);
            DribblingDao dribblingDao = new DribblingDao(conn);
            PhysicalDao physicalDao = new PhysicalDao(conn);

            // Получаем список всех игроков
            List<Gamer> gamers = gamerDao.findAll();

            for (Gamer gamer : gamers) {
                // Достаем показатели скорости для каждого игрока
                Pace pace = paceDao.getPaceByGamerId(gamer.getId());
                Defending defense = defenseDao.findByGamerId(gamer.getId());
                Shooting shooting = shootingDao.findByGamerId(gamer.getId());
                Passing passing = passingDao.findByGamerId(gamer.getId());
                Dribbling dribbling = dribblingDao.findByGamerId(gamer.getId());
                Physical physical = physicalDao.findByGamerId(gamer.getId());
                backupList.add(new GamerBackupDto(gamer, pace, defense, shooting, passing, dribbling, physical));
            }

            // Настраиваем ObjectMapper для красивого форматирования JSON
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

            return objectMapper.writeValueAsString(backupList);

        } catch (Exception e) {
            System.err.println("Ошибка при экспорте резервной копии: " + e.getMessage());
            return "[]";
        }
    }
}