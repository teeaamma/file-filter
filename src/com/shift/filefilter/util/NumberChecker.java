package com.shift.filefilter.util;

public final class NumberChecker {

    private static final String INTEGER_REGEX = "[+-]?\\d+";
    private static final String FLOAT_REGEX = "[+-]?\\d+(\\.\\d+)?([eE][-+]?\\d+)?";

    private NumberChecker(){}

    public static boolean checkInteger(String number){
        if (number == null) return false;
        return number.matches(INTEGER_REGEX);
    }

    public static boolean checkFloat(String number){
        if (number == null) return false;
        return number.matches(FLOAT_REGEX);
    }
}
