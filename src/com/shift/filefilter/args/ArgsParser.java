package com.shift.filefilter.args;

import java.util.ArrayList;

public class ArgsParser {

    public static Args parse(String[] args){

        if (args.length == 0)
            throw new ArgsException("Не переданы аргументы");

        ArrayList<String> inputFiles = new ArrayList<>();
        String outputPath = ".";
        String prefix = "";
        boolean append = false;
        boolean shortStats = false;
        boolean fullStats = false;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-o" -> {
                    if (i + 1 >= args.length) throw new ArgsException("Не задан параметр для флага -o");
                    outputPath = args[++i];
                }
                case "-p" -> {
                    if (i + 1 >= args.length) throw new ArgsException("Не задан параметр для флага -p");
                    prefix = args[++i];
                }
                case "-a" -> append = true;
                case "-s" -> shortStats = true;
                case "-f" -> fullStats = true;
                default -> inputFiles.add(args[i]);
            }
        }

        if (shortStats && fullStats) throw new ArgsException("Нельзя одновременно использовать -s и -f");

        if (inputFiles.isEmpty()) throw new ArgsException("Не указаны входные файлы");

        return new Args(inputFiles, outputPath, prefix, append, shortStats, fullStats);
    }
}
