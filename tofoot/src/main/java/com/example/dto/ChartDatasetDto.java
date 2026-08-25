package com.example.dto;

import java.util.List;

public class ChartDatasetDto {
    private String label;             // Имя игрока
    private List<Integer> data;       // Значения (например: [90, 85, 70, 88...])
    private String borderColor;       // Цвет рамки/линии
    private String backgroundColor;   // Цвет заливки

    public ChartDatasetDto(String label, List<Integer> data, String borderColor, String backgroundColor) {
        this.label = label;
        this.data = data;
        this.borderColor = borderColor;
        this.backgroundColor = backgroundColor;
    }

    // Геттеры и сеттеры
    public String getLabel() { return label; }
    public List<Integer> getData() { return data; }
    public String getBorderColor() { return borderColor; }
    public String getBackgroundColor() { return backgroundColor; }
}