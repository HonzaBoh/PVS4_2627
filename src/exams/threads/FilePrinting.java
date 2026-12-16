package exams.threads;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

public class FilePrinting {
    static int fileCounter = 0;
    static int min = -20;
    static int max = 20;
    static int sleepDuration = 4000;

    public static void main(String[] args) {
        Thread fileGen = new Thread(() -> {
            Random random = new Random();
            for (;;){
                try(PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter("data"+fileCounter+".txt")))) {
                    for (int i = 0; i < 20; i++) {
                        pw.println(random.nextInt(min, max+1));
                    }
                    fileCounter++;
                } catch (IOException e ){
                    System.out.println("Printing file error");
                }
                try {
                    Thread.sleep(sleepDuration);
                } catch (InterruptedException e) {
                    System.out.println("Thread died");
                }
            }
        });
        fileGen.setDaemon(true);
        fileGen.start();
        System.out.println("Zacinam generovat...");
        Scanner sc = new Scanner(System.in);
        System.out.println("Zadano... " + sc.nextLine());
        System.out.println("End?");
    }

}
