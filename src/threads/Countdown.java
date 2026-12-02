package threads;

import javax.swing.*;
import java.util.Scanner;

public class Countdown {
    static final String SECRET = "klic";
    static String userInput = "";
    static boolean isDone = false;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Countdown example:");
        //hlavni vlakno: pocita
        //vedlejsi: posloucha input
        //kdyz hlavni skonci, musi koncit i to vedlejsi
        Thread input = new Thread(() -> {
            //osklive psani do konzole
//            Scanner sc = new Scanner(System.in);
//            System.out.println("Heslo: ");
//            userInput = sc.nextLine();

            //GUI pristup?
            userInput = JOptionPane.showInputDialog("Zadej heslo");
            //bohuzel, je silnejsi jak ten daemon u threadu, udrzi ho nazivu
            isDone = true;
        });
        input.setDaemon(true);
        input.start();

        for (int i = 0; i < 10; i++) {
            if (isDone){
                break; //stihl jsem heslo, nema cenu dal pocitat
            }
            System.out.println(10 - i + " seconds remaining...");
            Thread.sleep(1000);
        }
        //pres obyc scanner - nutno Daemon
        //pres GUI - nutny interrupt rucne
        //DUVOD: daemon je supr, ale Interrupt je jistota
        input.interrupt();
        System.out.println("Password OK? " + (userInput.equals(SECRET)));

        System.out.println("Main done");
    }
}
