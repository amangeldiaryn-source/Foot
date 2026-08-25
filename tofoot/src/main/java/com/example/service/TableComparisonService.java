package com.example.service;

import com.example.Gamer;
import java.util.*;

public class TableComparisonService {

    public static class AttributeComparisonResult {
        private String attributeName;
        private Map<Integer, Integer> gamerValues; // gamerId -> значение
        private Integer maxValue;                 // Максимальное значение среди всех

        public AttributeComparisonResult(String attributeName, Map<Integer, Integer> gamerValues, Integer maxValue) {
            this.attributeName = attributeName;
            this.gamerValues = gamerValues;
            this.maxValue = maxValue;
        }

        public String getAttributeName() { return attributeName; }
        public Map<Integer, Integer> getGamerValues() { return gamerValues; }
        public Integer getMaxValue() { return maxValue; }
    }

    /**
     * Сравнивает атрибут у нескольких игроков и находит наивысший показатель
     */
    public AttributeComparisonResult compareAttribute(String attrName, List<Gamer> gamers, java.util.function.Function<Gamer, Integer> getter) {
        Map<Integer, Integer> valuesMap = new HashMap<>();
        int maxVal = -1;

        for (Gamer gamer : gamers) {
            if (gamer != null) {
                Integer val = getter.apply(gamer);
                if (val != null) {
                    valuesMap.put(gamer.getId(), val);
                    if (val > maxVal) {
                        maxVal = val;
                    }
                }
            }
        }

        return new AttributeComparisonResult(attrName, valuesMap, maxVal > -1 ? maxVal : null);
    }
}