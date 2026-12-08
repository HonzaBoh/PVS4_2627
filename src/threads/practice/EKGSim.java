package threads.practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class EKGSim {
    public static final int SIM_DURATION = 10;
    public static ArrayList<Integer> beats = new ArrayList<>();

    //simulace
    //2 dodatecna vlakna
    //1 generuje/simuluje data pro EKG
    //random cislo (40,80)
    //kazdou 1/4 vteriny
    //po urcitou dobu - konstanta
    //Dalsi vlakno generuje statistiky
    //mysleno: min, max, avg
    //kazde 2 vteriny
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Simulace zacina");
        Thread dataGen = new Thread(() -> {
            int totalDuration = (SIM_DURATION*1000)/250;
            for (int i = 0; i < totalDuration; i++) {
                Random r = new Random();
                beats.add(r.nextInt(40,80));
                try {
                    Thread.sleep(250);
                } catch (InterruptedException e) {
                    System.err.println("Datagen died :(");
                }
            }
        });

        Thread stats = new Thread(() -> {
           for (;;){
               try {
                   Thread.sleep(1000);
               } catch (InterruptedException e) {
                   System.err.println("Stats died :(");
               }
               System.out.println("Min: " + Collections.min(beats)
                                + ", Max: " + Collections.max(beats)
                                + ", Avg: " + beats.stream().mapToInt(Integer::intValue).average());
           }
        });

        stats.setDaemon(true);
        dataGen.start();
        stats.start();

        //join asi prijde - slusnost
        dataGen.join();
        System.out.println("Happy ending");
    }
}
