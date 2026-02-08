package com.shift.filefilter.stats.data;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;

public class IntegerFullStats {

    private int count = 0;
    private BigInteger min;
    private BigInteger max;
    private BigInteger sum;

    public void update(BigInteger number){
        if (count == 0){
            min = number;
            max = number;
            sum = number;
        } else {
            min = min.min(number);
            max = max.max(number);
            sum = sum.add(number);
        }
        count++;
    }

    private BigDecimal getAverage(){
        if (count == 0) return BigDecimal.ZERO;
        return new BigDecimal(sum).divide(BigDecimal.valueOf(count), MathContext.DECIMAL128);
    }

    @Override
    public String toString() {
        if (count == 0) return "Целые числа в исходном(ых) файле(ах) отсутствуют";
        return """
               Статистика по целым числам:
               Количество: %d
               Минимальное значение: %d
               Максимальное значение: %d
               Сумма: %d
               Среднее значение: %s
               """.formatted(count, min, max, sum, getAverage().stripTrailingZeros());
    }
}
