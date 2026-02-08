package com.shift.filefilter.io;

import com.shift.filefilter.stats.collector.StatsCollector;
import com.shift.filefilter.util.NumberChecker;

import java.io.*;
import java.math.BigDecimal;
import java.math.BigInteger;

public class FileProcessor {

    private final File outputPath;
    private final File integersFile;
    private final File floatsFile;
    private final File stringsFile;
    private final StatsCollector statsCollector;

    private boolean isOutputDirExists = false;

    public FileProcessor(String prefix, String outputPath, StatsCollector statsCollector) {
        this.outputPath = new File(outputPath);
        this.integersFile = new File(outputPath, prefix + "integers.txt");
        this.floatsFile = new File(outputPath, prefix + "floats.txt");
        this.stringsFile = new File(outputPath, prefix + "strings.txt");
        this.statsCollector = statsCollector;
    }

    public void cleanOutputFiles() throws IOException {
        File[] files = {integersFile, floatsFile, stringsFile};
        for (File file : files) {
            if (file.exists() && !file.delete())
                throw new IOException("Не удалось удалить файл: " + file.getName());
        }
    }

    public void process(String inputFile) throws IOException {

        BufferedWriter integerBw = null;
        BufferedWriter floatBw = null;
        BufferedWriter stringBw = null;

        try(BufferedReader br = new BufferedReader(new FileReader(inputFile))){
            String line;
            while ((line = br.readLine()) != null){
                checkIsOutputDirExists();

                if (NumberChecker.checkInteger(line)){
                    integerBw = getBufferedWriter(integerBw, integersFile);
                    integerBw.write(line);
                    integerBw.newLine();
                    if (statsCollector != null) statsCollector.updateInteger(new BigInteger(line));
                } else if (NumberChecker.checkFloat(line)){
                    floatBw = getBufferedWriter(floatBw, floatsFile);
                    floatBw.write(line);
                    floatBw.newLine();
                    if (statsCollector != null) statsCollector.updateFloat(new BigDecimal(line));
                } else {
                    stringBw = getBufferedWriter(stringBw, stringsFile);
                    stringBw.write(line);
                    stringBw.newLine();
                    if (statsCollector != null) statsCollector.updateString(line);
                }
            }
        } finally {
            if (integerBw != null) integerBw.close();
            if (floatBw != null) floatBw.close();
            if (stringBw != null) stringBw.close();
        }
    }

    private void checkIsOutputDirExists() throws IOException {
        if (!isOutputDirExists) {
            if (!outputPath.exists() && !outputPath.mkdirs())
                throw new IOException("Не удалось создать директорию: " + outputPath);
            isOutputDirExists = true;
        }
    }

    private BufferedWriter getBufferedWriter(BufferedWriter bw, File file) throws IOException {
        if (bw == null) bw = new BufferedWriter(new FileWriter(file, true));
        return bw;
    }
}
