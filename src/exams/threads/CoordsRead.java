package exams.threads;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CoordsRead {

    //Sem pridate vsechny :)
    static List<Coordinates> all = Collections.synchronizedList(new ArrayList<>());
    static List<Coordinates> topRight = Collections.synchronizedList(new ArrayList<>());
    static List<Coordinates> topLeft = Collections.synchronizedList(new ArrayList<>());
    static List<Coordinates> bottomRight = Collections.synchronizedList(new ArrayList<>());
    static List<Coordinates> bottomLeft = Collections.synchronizedList(new ArrayList<>());


    static void processOneFile(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            System.out.println(Thread.currentThread() + " is processing file " + fileName);
            String line;
            String[] params;
            Coordinates coord;
            int lineHelp = 0;
            while ((line = reader.readLine()) != null) {
                lineHelp++;
                params = line.split(",");
                coord = new Coordinates(Integer.parseInt(params[0]), Integer.parseInt(params[1]), fileName, lineHelp);
                all.add(coord);
                if (coord.getX() >= 0 && coord.getY() >= 0) topRight.add(coord);
                if (coord.getX() < 0 && coord.getY() >= 0) topLeft.add(coord);
                if (coord.getX() >= 0 && coord.getY() < 0) bottomRight.add(coord);
                if (coord.getX() < 0 && coord.getY() < 0) bottomLeft.add(coord);
            }
        } catch (IOException e) {
            System.err.println(":(");
        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        //single thread pristup
        String basename = "data/coords";
        int amount = 50;
        //vse singlethread (muzete pouzit pro kontrolu):
        long startSingle = System.currentTimeMillis();
        for (int i = 0; i < amount; i++) {
            int currentFileNum = i;
            processOneFile(basename + currentFileNum + ".txt");
        }
        long stopSingle = System.currentTimeMillis();

        System.out.println(all.size());
        System.out.println(topRight.size());
        System.out.println(topLeft.size());
        System.out.println(bottomLeft.size());
        System.out.println(bottomRight.size());
        System.out.println("Final check :) " + (topLeft.size() + topRight.size() + bottomRight.size() + bottomLeft.size()));

        all.clear();
        topRight.clear();;
        topLeft.clear();
        bottomLeft.clear();
        bottomRight.clear();



        int workers = 4;
        ExecutorService exec = Executors.newFixedThreadPool(workers);

        long startMulti = System.currentTimeMillis();
        for (int i = 0; i < amount; i++) {
            int currentFileNum = i;
            exec.submit(() -> {
                processOneFile(basename + currentFileNum + ".txt");
            });
        }
        exec.shutdown();
        exec.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
//
//
        System.out.println(all.size());
        System.out.println(topRight.size());
        System.out.println(topLeft.size());
        System.out.println(bottomLeft.size());
        System.out.println(bottomRight.size());
        System.out.println("Final check :) " + (topLeft.size() + topRight.size() + bottomRight.size() + bottomLeft.size()));
        long stopMulti = System.currentTimeMillis();

        System.out.println("Duration(SingleThread): " + (stopSingle - startSingle) + " ms");
        System.out.println("Duration(" +workers + " threads): " + (stopMulti - startMulti) + " ms");

    }
}

class Coordinates {
    int x, y;
    //soubor, ve kterem se souradnice nachazi
    String originFile;
    //radka v onom souboru
    int lineNum;

    public Coordinates(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Coordinates(int x, int y, String originFile, int lineNum) {
        this.x = x;
        this.y = y;
        this.originFile = originFile;
        this.lineNum = lineNum;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String getOriginFile() {
        return originFile;
    }

    public int getLineNum() {
        return lineNum;
    }

    @Override
    public String toString() {
        return "[" + x + "," + y + "]";
    }
}
