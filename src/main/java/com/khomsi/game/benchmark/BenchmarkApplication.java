package com.khomsi.game.benchmark;

import com.khomsi.game.algorithms.sorting.BubbleSort;
import com.khomsi.game.algorithms.sorting.InsertionSort;
import com.khomsi.game.algorithms.sorting.MergeSort;
import com.khomsi.game.algorithms.sorting.QuickSort;
import com.khomsi.game.algorithms.sorting.SelectionSort;
import com.khomsi.game.algorithms.sorting.ShellSort;
import com.khomsi.game.algorithms.sorting.SortAlgorithm;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Entry point of the benchmark. It is independent from the game: it does not start
 * GameManager or any Swing window.
 *
 * <p>Usage (after "mvn clean compile"):
 * <pre>
 *   java -cp target/classes com.khomsi.game.benchmark.BenchmarkApplication
 *   java -cp target/classes com.khomsi.game.benchmark.BenchmarkApplication --quick
 *   java -cp target/classes com.khomsi.game.benchmark.BenchmarkApplication --output my_results.csv
 * </pre>
 */
public final class BenchmarkApplication {

    private BenchmarkApplication() {
    }

    public static void main(String[] args) throws IOException {
        boolean quick = false;
        Path output = Path.of("results", "benchmark_results.csv");
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("--quick")) {
                quick = true;
            } else if (args[i].equals("--output") && i + 1 < args.length) {
                output = Path.of(args[++i]);
            }
        }

        List<SortAlgorithm<Integer>> algorithms = List.of(
                new BubbleSort<>(),
                new SelectionSort<>(),
                new InsertionSort<>(),
                new ShellSort<>(),
                new MergeSort<>(),
                new QuickSort<>());

        BenchmarkConfig config = quick ? BenchmarkConfig.quick() : BenchmarkConfig.full();
        System.out.println("Benchmark started (" + (quick ? "quick" : "full") + " mode)...");

        BenchmarkRunner runner = new BenchmarkRunner(algorithms, config, System.out::println);
        List<BenchmarkResult> results = runner.runAll();

        CsvExporter.write(output, results);
        System.out.println("Done. " + results.size() + " rows written to " + output.toAbsolutePath());
    }
}
