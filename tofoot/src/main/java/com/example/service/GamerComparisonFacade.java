package com.example.service;

import com.example.Gamer;
import com.example.Pace;
import com.example.dto.BubblePointDto;
import com.example.dto.ChartDatasetDto;

import java.util.ArrayList;
import java.util.List;

public class GamerComparisonFacade {

    /**
     * Формирует точки для пузырькового графика "Возраст / Потенциал"
     */
    public List<BubblePointDto> buildAgePotentialChartData(List<Gamer> gamers) {
        List<BubblePointDto> points = new ArrayList<>();
        for (Gamer g : gamers) {
            if (g != null) {
                points.add(new BubblePointDto(
                    g.getName(), 
                    g.getAge(), 
                    g.getPotential(), 
                    g.getOverallRating()
                ));
            }
        }
        return points;
    }

    /**
     * Создает датасет для графика категории Pace (Скорость)
     */
    public ChartDatasetDto buildPaceDataset(Gamer gamer, Pace pace, String colorBorder, String colorBg) {
        List<Integer> paceValues = new ArrayList<>();
        if (pace != null) {
            paceValues.add(pace.getAcceleration());
            paceValues.add(pace.getSprintSpeed());
        }

        return new ChartDatasetDto(
            gamer.getName(),
            paceValues,
            colorBorder,
            colorBg
        );
    }
}