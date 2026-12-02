package threads;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

public class NumbersThreads {
    public static void main(String[] args) {
        String filePath = "data/numbers.txt";

         generateSampleSize(filePath, 50_000_000);

//        long startTime = System.currentTimeMillis();
        long startTime = System.nanoTime();
        List<Integer> numbers = loadFile(filePath);
        long stopTime = System.nanoTime();

        double elapseTimeMsSerial = (stopTime - startTime) / 1_000_000.0;
        System.out.printf("Elapsed time (loading file): %.4f ms\n", elapseTimeMsSerial);

        startTime = System.nanoTime(); // Start timer
        serial(numbers);
        stopTime = System.nanoTime(); // Stop timer

        elapseTimeMsSerial = (stopTime - startTime) / 1_000_000.0;
        System.out.printf("Elapsed time (serial statistics): %.4f ms\n", elapseTimeMsSerial);

        startTime = System.nanoTime(); // Start timer
        parallel(numbers);
        stopTime = System.nanoTime(); // Stop timer

        double elapseTimeMsParallel = (stopTime - startTime) / 1_000_000.0;
        System.out.printf("Elapsed time (parallel statistics): %.4f ms\n", elapseTimeMsParallel);

        System.out.printf("Total speed up: %.2f \n", elapseTimeMsSerial / elapseTimeMsParallel);
    }

    private static void parallel(List<Integer> numbers) {
        // Spustit 4 vlákna
        // 1 na každou statistiku
        Thread t1 = new Thread(() -> System.out.println(getAvg(numbers)));
        Thread t2 = new Thread(() -> System.out.println(getMin(numbers)));
        Thread t3 = new Thread(() -> System.out.println(getMax(numbers)));
        Thread t4 = new Thread(() -> System.out.println(getSuma(numbers)));

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            System.err.println("thread has died :-C");
            System.err.println(e.getMessage());
        }
    }

    private static void serial(List<Integer> numbers) {
        // AVG
        System.out.println(getAvg(numbers));
        // MIN
        System.out.println(getMin(numbers));
        // MAX
        System.out.println(getMax(numbers));
        // SUMA
        System.out.println(getSuma(numbers));
    }

    private static long getSuma(List<Integer> numbers) {
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }

    private static int getMin(List<Integer> numbers) {
        return numbers.stream().min(Integer::compare).get();
    }

    private static double getAvg(List<Integer> numbers) {
        return numbers.stream().mapToInt(Integer::intValue).average().getAsDouble();
    }

    private static int getMax(List<Integer> numbers) {
        return numbers.stream().max(Integer::compare).get();
    }

    private static List<Integer> loadFile(String filePath) {
        try (Stream<String> lines = Files.lines(Path.of(filePath))) {
            return lines.map(Integer::parseInt).toList();
        } catch (IOException e) {
            System.err.println("Smolík\n" + e.getMessage());
        }

        return null;
    }

    private static void generateSampleSize(String filePath, int size) {
        Random rng = new Random();

        try (PrintWriter pw = new PrintWriter(filePath)) {
            for (int i = 0; i < size; i++) {
                int nahodneCislo = rng.nextInt(Integer.MIN_VALUE, Integer.MAX_VALUE);
                pw.print("%d\n".formatted(nahodneCislo));
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
