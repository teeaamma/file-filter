package com.shift.filefilter.stats.data;

import java.math.BigDecimal;
import java.math.MathContext;

public class FloatFullStats {

    private int count = 0;
    private BigDecimal min;
    private BigDecimal max;
    private BigDecimal sum;

    public void update(BigDecimal number){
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
        return sum.divide(BigDecimal.valueOf(count), MathContext.DECIMAL128);
    }

    @Override
    public String toString() {
        if (count == 0) return "Вещественные числа в исходном(ых) файле(ах) отсутствуют";
        return """
               Статистика по вещественным числам:
               Количество: %d
               Минимальное значение: %s
               Максимальное значение: %s
               Сумма: %s
               Среднее значение: %s
               """.formatted(count, min, max, sum, getAverage().stripTrailingZeros());
    }
}
