package com.shift.filefilter.stats.data;

public class StringFullStats {

    private int count = 0;
    private int lenMin;
    private int lenMax;

    public void update(String line){
        int len = line.length();
        if (count == 0){
            lenMin = len;
            lenMax = len;
        } else {
            lenMin = Math.min(lenMin, len);
            lenMax = Math.max(lenMax, len);
        }
        count++;
    }

    @Override
    public String toString() {
        if (count == 0) return "Строки в исходном(ых) файле(ах) отсутствуют";
        return """
               Статистика по строкам:
               Количество: %d
               Минимальная длина строки: %s
               Максимальная длина строки: %s
               """.formatted(count, lenMin, lenMax);
    }

}
