package com.shift.filefilter.stats.collector;

import java.math.BigDecimal;
import java.math.BigInteger;

public class ShortStatsCollector implements StatsCollector {

    private int integerCount = 0;
    private int floatCount = 0;
    private int stringCount = 0;

    @Override
    public void updateInteger(BigInteger number) {
        integerCount++;
    }

    @Override
    public void updateFloat(BigDecimal number) {
        floatCount++;
    }

    @Override
    public void updateString(String line) {
        stringCount++;
    }

    @Override
    public String getStats() {
        return """
               Количество целых чисел: %d
               Количество вещественных чисел: %d
               Количество строк: %d
               """.formatted(integerCount, floatCount, stringCount);
    }
}
