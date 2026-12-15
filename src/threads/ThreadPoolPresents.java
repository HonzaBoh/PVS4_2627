package threads;

import java.io.*;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ThreadPoolPresents {
    public static List<Present> presentList = Collections.synchronizedList(new ArrayList<>());

    public static void loadOneFile(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(Path.of(path).toFile()))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] tokens = line.trim().split(";");

                presentList.add(new Present(
                        tokens[0],
                        tokens[1],
                        Integer.parseInt(tokens[2]),
                        Boolean.parseBoolean(tokens[3])
                ));
            }

        } catch (FileNotFoundException e) {
            System.err.println("File not found, provide correct path. (Provided: " + path + ")");
        } catch (IOException e) {
            System.err.println("Something went wrong");
            System.err.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        String path = "data/darky/";
        String fileName = "seznam";
        int threadCount = 8;

        // pocet souboru A SLOZEK ve slozce "path"
        int fileCount = new File(path).listFiles().length;

        ExecutorService threadPool = Executors.newFixedThreadPool(threadCount);
        for (int i = 0; i < fileCount; i++) {
            int fileNumber = i;
            threadPool.submit(() -> {
                loadOneFile(path + fileName + fileNumber + ".txt");
            });
        }

        threadPool.shutdown();
        try {
            threadPool.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            System.err.println("Thread has died");
        }

        System.out.println(presentList.size());
    }
}

class Present {
    String recepient;
    String itemName;
    int qty;
    boolean isDefective;

    public Present(String recepient, String itemName, int qty, boolean isDefective) {
        this.recepient = recepient;
        this.itemName = itemName;
        this.qty = qty;
        this.isDefective = isDefective;
    }

    @Override
    public String toString() {
        return "Present{" +
                "recepient='" + recepient + '\'' +
                ", itemName='" + itemName + '\'' +
                ", qty=" + qty +
                ", isDefective=" + isDefective +
                '}';
    }
}