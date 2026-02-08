package com.shift.filefilter.stats.collector;

import java.math.BigDecimal;
import java.math.BigInteger;

public interface StatsCollector {

    void updateInteger(BigInteger number);

    void updateFloat(BigDecimal number);

    void updateString(String line);

    String getStats();
}
