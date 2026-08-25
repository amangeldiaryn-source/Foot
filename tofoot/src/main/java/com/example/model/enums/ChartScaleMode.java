package com.example.model.enums;

public enum ChartScaleMode {
    AUTO,
    FIXED;

    /**
     * Класс-обертка для хранения диапазона осей
     */
    public static class ScaleRange {
        private final int min;
        private final int max;

        public ScaleRange(int min, int max) {
            this.min = min;
            this.max = max;
        }

        public int getMin() { return min; }
        public int getMax() { return max; }
    }
}