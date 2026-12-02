package threads;

public class DaemonsIntro {

    static void doProgress(){
        int progress = 0;
        while (progress <= 100){
            System.out.println("Current progress: " + progress +"%");
            progress += (int)(Math.random()*7+1);
            try{
                Thread.sleep(500);
            }catch (InterruptedException e){
                System.err.println("Thread died :(");
            }
        }
        System.out.println("Done 100 %");
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main starts");
        Thread t = new Thread(() -> {
            System.out.println("Starting progress monitor");
            doProgress();
        });
        //var2 - program neceka, ukonci se a Thread proste skonci
        //NESMI byt uz spusteny
        t.setDaemon(true);
        t.start();
        System.out.println(t.isDaemon());
        System.out.println("Setting as daemon...");
        Thread.sleep(5000);

        //var0: main neceka - nemumsim psat nic, ale program neskonci

        //  var1: main pocka:
//        t.join();


        System.out.println("Main is done");


    }
}
