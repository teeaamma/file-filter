package com.shift.filefilter.args;

import java.util.List;

public record Args(
        List<String> inputFiles,
        String outputPath,
        String prefix,
        boolean append,
        boolean shortStats,
        boolean fullStats
) {
}