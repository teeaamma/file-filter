package com.shift.filefilter;

import com.shift.filefilter.args.ArgsParser;
import com.shift.filefilter.args.Args;
import com.shift.filefilter.io.FileProcessor;
import com.shift.filefilter.stats.collector.StatsCollector;
import com.shift.filefilter.stats.collector.ShortStatsCollector;
import com.shift.filefilter.stats.collector.FullStatsCollector;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        try {
            Args arguments = ArgsParser.parse(args);

            StatsCollector statsCollector = getStatsCollector(arguments.fullStats(), arguments.shortStats());

            FileProcessor fileProcessor = new FileProcessor(arguments.prefix(), arguments.outputPath(), statsCollector);
            if (!arguments.append()) fileProcessor.cleanOutputFiles();
            processFiles(fileProcessor, arguments.inputFiles());

            if (statsCollector != null) System.out.println(statsCollector.getStats());

            System.exit(0);
        } catch (Exception e){
            System.out.println(e.getMessage());
            System.exit(1);
        }
    }

    private static StatsCollector getStatsCollector(boolean fullStats, boolean shortStats){
        if (fullStats) return new FullStatsCollector();
        if (shortStats) return new ShortStatsCollector();
        return null;
    }

    private static void processFiles(FileProcessor fileProcessor, List<String> inputFiles) throws IOException {
        for (String file : inputFiles) {
            try{
                fileProcessor.process(file);
            } catch (FileNotFoundException e){
                System.out.println("Не существует файла с именем: " + file);
            }
        }
    }
}
