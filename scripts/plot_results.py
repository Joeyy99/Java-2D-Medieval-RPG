"""
Draws charts from the benchmark CSV.

Usage (from the project root):
    pip install matplotlib
    python scripts/plot_results.py                                   # uses results/benchmark_results.csv
    python scripts/plot_results.py results/benchmark_results.csv results/charts

It creates three PNG files: time.png, comparisons.png and moves.png.
Each one has one chart per dataset type; every line is one algorithm.
The value plotted for each point is the MEDIAN of the repetitions.
"""
import csv
import statistics
import sys
from collections import defaultdict
from pathlib import Path

import matplotlib

matplotlib.use("Agg")  # draw to files, no window needed
import matplotlib.pyplot as plt

DATASET_ORDER = ["sorted", "reversed", "random", "repeated", "nearly_sorted"]
METRICS = [
    ("time_ns", "time.png", "Time (ms)", 1_000_000),   # nanoseconds -> milliseconds
    ("comparisons", "comparisons.png", "Comparisons", 1),
    ("moves", "moves.png", "Moves (array writes)", 1),
]


def read_rows(csv_path):
    with open(csv_path, newline="", encoding="utf-8") as f:
        return list(csv.DictReader(f))


def median_by_case(rows, metric):
    """Returns {(dataset, algorithm): {size: median value}}."""
    grouped = defaultdict(list)
    for row in rows:
        key = (row["dataset_type"], row["algorithm"], int(row["size"]))
        grouped[key].append(float(row[metric]))
    result = defaultdict(dict)
    for (dataset, algorithm, size), values in grouped.items():
        result[(dataset, algorithm)][size] = statistics.median(values)
    return result


def draw(rows, metric, filename, ylabel, divisor, out_dir):
    medians = median_by_case(rows, metric)
    datasets = [d for d in DATASET_ORDER if any(k[0] == d for k in medians)]
    algorithms = sorted({k[1] for k in medians})

    fig, axes = plt.subplots(2, 3, figsize=(16, 9), squeeze=False)
    for ax, dataset in zip(axes.flat, datasets):
        for algorithm in algorithms:
            series = medians.get((dataset, algorithm), {})
            sizes = sorted(series)
            # A value of 0 cannot be drawn on a log axis, so those points are skipped
            points = [(s, series[s] / divisor) for s in sizes if series[s] > 0]
            if points:
                ax.plot([p[0] for p in points], [p[1] for p in points], marker="o", label=algorithm)
        ax.set_xscale("log")
        ax.set_yscale("log")
        ax.set_title(dataset.replace("_", " "))
        ax.set_xlabel("Number of elements")
        ax.set_ylabel(ylabel)
        ax.grid(True, which="both", alpha=0.3)
    for ax in list(axes.flat)[len(datasets):]:
        ax.axis("off")
    handles, labels = axes.flat[0].get_legend_handles_labels()
    fig.legend(handles, labels, loc="lower right", ncol=1, fontsize=11)
    fig.suptitle(ylabel + " by algorithm and dataset type (log-log scale)")
    fig.tight_layout()
    fig.savefig(out_dir / filename, dpi=130)
    plt.close(fig)
    print("Created", out_dir / filename)


def main():
    csv_path = Path(sys.argv[1]) if len(sys.argv) > 1 else Path("results/benchmark_results.csv")
    out_dir = Path(sys.argv[2]) if len(sys.argv) > 2 else Path("results/charts")
    out_dir.mkdir(parents=True, exist_ok=True)
    rows = read_rows(csv_path)
    for metric, filename, ylabel, divisor in METRICS:
        draw(rows, metric, filename, ylabel, divisor, out_dir)


if __name__ == "__main__":
    main()
