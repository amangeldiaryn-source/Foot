package com.example;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.util.List;

public class BackupImportService {

    private final GamerDao gamerDao;

    public BackupImportService() {
        this.gamerDao = new GamerDao();
    }

    /**
     * Читает резервную копию из файла и сохраняет данные в БД.
     * @param filePath путь к JSON-файлу
     */
    public void importFromFile(String filePath) {
        try {
            String jsonContent = new String(Files.readAllBytes(Paths.get(filePath)));
            importFromJsonString(jsonContent);
        } catch (Exception e) {
            System.err.println("Ошибка при чтении файла бэкапа: " + e.getMessage());
        }
    }

    /**
     * Принимает JSON-строку с данными и сохраняет в базу данных Postgres.
     * @param jsonContent строка в формате JSON
     */
    public void importFromJsonString(String jsonContent) {
        ObjectMapper objectMapper = new ObjectMapper();

        try (Connection conn = DatabaseConnection.getConnection()) {
            PaceDao paceDao = new PaceDao(conn);

            // Десериализуем JSON в список объектов GamerBackupDto
            List<GamerBackupDto> backupList = objectMapper.readValue(
                    jsonContent, 
                    new TypeReference<List<GamerBackupDto>>() {}
            );

            for (GamerBackupDto dto : backupList) {
                Gamer gamer = dto.getGamer();
                
                // 1. Сохраняем игрока в БД (GamerDao запишет сгенерированный ID в объект gamer)
                gamerDao.save(gamer);

                // 2. Если есть показатели скорости (Pace), привязываем их к новому ID игрока и сохраняем
                if (dto.getPace() != null && gamer.getId() != null) {
                    Pace pace = dto.getPace();
                    pace.setGamerId(gamer.getId()); // Устанавливаем FK сгенерированного игрока
                    
                    paceDao.createPace(pace);
                }
            }

            System.out.println("Импорт завершен успешно! Загружено записей: " + backupList.size());

        } catch (Exception e) {
            System.err.println("Ошибка при сохранении данных из бэкапа в БД: " + e.getMessage());
        }
    }
}