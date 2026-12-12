package com.khomsi.game.benchmark;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CsvExporterTest {

    @Test
    void writesHeaderAndOneLinePerResult() throws IOException {
        Path file = Files.createTempFile("benchmark-test", ".csv");
        List<BenchmarkResult> results = List.of(
                new BenchmarkResult("Bubble Sort", DatasetType.NEARLY_SORTED, 100, 1, 1500L, 99L, 5L, 10L),
                new BenchmarkResult("Quick Sort", DatasetType.RANDOM, 10, 2, 800L, 20L, 4L, 8L));

        CsvExporter.write(file, results);
        List<String> lines = Files.readAllLines(file);
        Files.deleteIfExists(file);

        assertEquals(3, lines.size());
        assertEquals("algorithm,dataset_type,size,run,time_ns,comparisons,swaps,moves", lines.get(0));
        assertEquals("Bubble Sort,nearly_sorted,100,1,1500,99,5,10", lines.get(1));
        assertEquals("Quick Sort,random,10,2,800,20,4,8", lines.get(2));
    }
}
