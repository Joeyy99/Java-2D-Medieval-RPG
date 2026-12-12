package com.khomsi.game.benchmark;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Writes the benchmark results to a CSV file that Excel or the plot script can read. */
public final class CsvExporter {

    public static final String HEADER =
            "algorithm,dataset_type,size,run,time_ns,comparisons,swaps,moves";

    private CsvExporter() {
    }

    public static void write(Path file, List<BenchmarkResult> results) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add(HEADER);
        for (BenchmarkResult r : results) {
            lines.add(escape(r.algorithm()) + ","
                    + r.datasetType().label() + ","
                    + r.size() + ","
                    + r.run() + ","
                    + r.timeNanos() + ","
                    + r.comparisons() + ","
                    + r.swaps() + ","
                    + r.moves());
        }
        Path parent = file.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.write(file, lines, StandardCharsets.UTF_8);
    }

    /** Wraps a value in quotes if it contains a comma or a quote. */
    private static String escape(String value) {
        if (value.contains(",") || value.contains("\"")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
