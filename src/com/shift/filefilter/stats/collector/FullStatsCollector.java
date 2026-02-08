package com.shift.filefilter.stats.collector;

import com.shift.filefilter.stats.data.FloatFullStats;
import com.shift.filefilter.stats.data.IntegerFullStats;
import com.shift.filefilter.stats.data.StringFullStats;

import java.math.BigDecimal;
import java.math.BigInteger;

public class FullStatsCollector implements StatsCollector {

    private final IntegerFullStats integerStats = new IntegerFullStats();
    private final FloatFullStats floatStats = new FloatFullStats();
    private final StringFullStats stringStats = new StringFullStats();

    @Override
    public void updateInteger(BigInteger number) {
        integerStats.update(number);
    }

    @Override
    public void updateFloat(BigDecimal number) {
        floatStats.update(number);
    }

    @Override
    public void updateString(String line) {
        stringStats.update(line);
    }

    @Override
    public String getStats() {
        return integerStats.toString() + '\n' +
                floatStats.toString() + '\n' +
                stringStats.toString();
    }
}
