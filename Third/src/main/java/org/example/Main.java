package org.example;

import java.util.Arrays;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.LogRecord;

public class Main {
    private static final int[] SIZES = {10, 100, 1_000, 2_000, 4_000, 8_000, 16_000, 32_000, 64_000, 128_000};
    private static final int WARMUP_RUNS = 3;
    private static final int MEASURE_RUNS = 5;

    public static void main(String[] args) throws IOException {
        System.out.println("Начинаем замеры сложности алгоритмов...");

        try (PrintWriter writer = new PrintWriter(new FileWriter("results.csv"))) {
            writer.println("Algorithm;Case;N;Run1;Run2;Run3;Run4;Run5;Average(ns)");

            runIndexAccessTest(writer);
            runBinarySearchTest(writer);
            runLinearSearchTest(writer);
            runCountElementsTest(writer);
            runFindMaxTest(writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Замеры завершены. Результаты сохранены в файл results.csv");
    }

    private static long measure(Runnable algorithm) {
        long start = System.nanoTime();
        algorithm.run();
        return System.nanoTime() - start;
    }

    private static void logResults(PrintWriter writer, String alg, String caseName, int n, long[] times) {
        long sum = 0;
        StringBuilder sb = new StringBuilder();
        sb.append(alg).append(";").append(caseName).append(";").append(n).append(";");
        for (long t : times) {
            sb.append(t).append(";");
            sum += t;
        }
        long avg = sum / times.length;
        sb.append(avg);
        writer.println(sb.toString());

        System.out.printf("%s [%s] N=%d, Среднее: %d нс%n", alg, caseName, n, avg);
    }

    private static void runIndexAccessTest(PrintWriter writer) {
        Random rand = new Random();
        for (int n : SIZES) {
            int[] arr = new int[n];
            int[] indexes = new int[1000];
            for (int i = 0; i < n; i++) {
                arr[i] = i;
            }
            for (int i = 0; i < indexes.length; i++) {
                indexes[i] = rand.nextInt(n);
            }

            for (int i = 0; i < WARMUP_RUNS; i++) {
                for (int idx : indexes) {
                    int x = arr[idx];
                }
            }

            long[] times = new long[MEASURE_RUNS];
            for (int i = 0; i < MEASURE_RUNS; i++) {
                times[i] = measure(() -> {
                    long sum = 0;
                    for (int ind : indexes) {
                        sum += arr[ind];
                    }
                    if (sum == -1) System.out.print("");
                });
            }
            logResults(writer, "IndexAccess", "Random", n, times);
        }
    }

    private static void runBinarySearchTest (PrintWriter writer) {
        for (int n : SIZES) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = i * 2;
            int[] targets = {0, arr[n/2], -1};
            String[] cases = {"First", "Random", "Missing"};

            for (int c = 0; c < cases.length; c++) {
                int target = targets[c];
                // Прогрев
                for (int i = 0; i < WARMUP_RUNS; i++) binarySearch(arr, target);

                long[] times = new long[MEASURE_RUNS];
                for (int r = 0; r < MEASURE_RUNS; r++) {
                    times[r] = measure(() -> binarySearch(arr, target));
                }
                logResults(writer, "BinarySearch", cases[c], n, times);
            }
        }
    }

    private static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    private static void runLinearSearchTest(PrintWriter writer) {
        for (int n : SIZES) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = i;

            int[] targets = {0, arr[n/2], -1};
            String[] cases = {"First", "Random", "Missing"};

            for (int c = 0; c < cases.length; c++) {
                int target = targets[c];
                for (int i = 0; i < WARMUP_RUNS; i++) linearSearch(arr, target);

                long[] times = new long[MEASURE_RUNS];
                for (int r = 0; r < MEASURE_RUNS; r++) {
                    times[r] = measure(() -> linearSearch(arr, target));
                }
                logResults(writer, "LinearSearch", cases[c], n, times);
            }
        }
    }

    private static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    private static void runCountElementsTest(PrintWriter writer) {
        Random rand = new Random();
        for (int n : SIZES) {
            int[] arr = new int[n];

            Arrays.fill(arr, 100);
            runCountCase(writer, "CountElements", "AllMatch", n, arr, 50);

            for (int i = 0; i < n; i++) arr[i] = rand.nextInt(100);
            runCountCase(writer, "CountElements", "Random", n, arr, 50);

            Arrays.fill(arr, 10);
            runCountCase(writer, "CountElements", "NoneMatch", n, arr, 50);
        }
    }

    private static void runCountCase(PrintWriter writer, String alg, String caseName, int n, int[] arr, int target) {
        for (int i = 0; i < WARMUP_RUNS; i++) countGreater(arr, target);

        long[] times = new long[MEASURE_RUNS];
        for (int r = 0; r < MEASURE_RUNS; r++) {
            times[r] = measure(() -> countGreater(arr, target));
        }
        logResults(writer, alg, caseName, n, times);
    }

    private static int countGreater(int[] arr, int target) {
        int count = 0;
        for (int val : arr) {
            if (val > target) count++;
        }
        return count;
    }

    private static void runFindMaxTest(PrintWriter writer) {
        Random rand = new Random();
        for (int n : SIZES) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = i;
            runMaxCase(writer, "Best (Increasing)", n, arr);

            for (int i = 0; i < n; i++) arr[i] = rand.nextInt(100000);
            runMaxCase(writer, "Average (Random)", n, arr);

            for (int i = 0; i < n; i++) arr[i] = i;
            runMaxCase(writer, "Worst (Decreasing)", n, arr);
        }
    }

    private static void runMaxCase(PrintWriter writer, String caseName, int n, int[] arr) {
        for (int i = 0; i < WARMUP_RUNS; i++) findMax(arr);

        long[] times = new long[MEASURE_RUNS];
        for (int r = 0; r < MEASURE_RUNS; r++) {
            times[r] = measure(() -> findMax(arr));
        }
        logResults(writer, "FindMax", caseName, n, times);
    }

    private static int findMax(int[] arr) {
        if (arr.length == 0) return -1;
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }
        return max;
    }
}
