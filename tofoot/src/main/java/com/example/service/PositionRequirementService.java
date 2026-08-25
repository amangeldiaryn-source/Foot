package com.example.service;

import java.util.*;

public class PositionRequirementService {

    private final Map<String, List<String>> positionRequirements = new HashMap<>();

    public PositionRequirementService() {
        positionRequirements.put("GK", Arrays.asList("speed", "physical"));
        positionRequirements.put("CB", Arrays.asList("defending", "physical", "speed"));
        positionRequirements.put("LB", Arrays.asList("defending", "physical", "passing", "speed", "dribbling"));
        positionRequirements.put("RB", Arrays.asList("defending", "physical", "passing", "speed", "dribbling"));
        positionRequirements.put("CDM", Arrays.asList("defending", "physical", "passing", "dribbling"));
        positionRequirements.put("CM", Arrays.asList("passing", "dribbling", "physical", "shooting"));
        positionRequirements.put("CAM", Arrays.asList("passing", "dribbling", "shooting"));
        positionRequirements.put("ST", Arrays.asList("shooting", "physical", "dribbling", "speed"));
    }

    /**
     * Возвращает список ключевых характеристик для позиции
     */
    public List<String> getRequirementsForPosition(String position) {
        if (position == null) return Collections.emptyList();
        String mainPos = position.split(",")[0].trim().toUpperCase();
        return positionRequirements.getOrDefault(mainPos, Arrays.asList("speed", "passing", "dribbling", "physical", "defending", "shooting"));
    }
}