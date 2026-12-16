package exams.threads;

import java.util.ArrayList;
import java.util.Random;

public class DiceRoller {
    static ArrayList<Integer> rolledNums = new ArrayList<>();
    final static int SIM_DURATION = 15;
    static int sixAmount = 0;
    static int sameAmount = 0;

    public static void main(String[] args) throws InterruptedException {
        Thread roller = new Thread(() -> {
            Random generator = new Random();
            int a, b;
            for (int i = 0; i < (SIM_DURATION*1000)/500; i++){
                a = generator.nextInt(1,7);
                b = generator.nextInt(1,7);
                rolledNums.add(a);
                rolledNums.add(b);
                if (a == b){
                    sameAmount++;
                }
                if (a == 6){
                    sixAmount++;
                }
                if (b == 6){
                    sixAmount++;
                }
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("Generating died");
                }
            }
        });


        Thread stats = new Thread(() -> {
            for (;;){
                System.out.println("Rolls: " + rolledNums.size() + ", 6: " + sixAmount + "x, same numbers in one roll: " + sameAmount);
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    System.out.println("Stats died");
                }
            }
        });
        stats.setDaemon(true);
        roller.start();
        stats.start();
        System.out.println("Starting simulation...");

        roller.join();
        System.out.println("Happy ending!");

    }

}
