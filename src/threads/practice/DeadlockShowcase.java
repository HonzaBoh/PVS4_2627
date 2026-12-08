package threads.practice;

public class DeadlockShowcase {
    public static void main(String[] args) {
        Object rukojmi = new Object();
        Object kamaradZlocince = new Object();

        Thread polda = new Thread(() -> {
            synchronized (kamaradZlocince){
                System.out.println("Držím zločince");

                waitOneSecond();

                System.out.println("Dej mi rukojmího");
                synchronized (rukojmi){
                    System.out.println("Povedlo se získat rukojmího");
                }
            }
        });

        Thread zlocinec = new Thread(() -> {
            synchronized (kamaradZlocince){
                System.out.println("Držím rukojmího");

                waitOneSecond();

                System.out.println("Dej mi kámoše");
                synchronized (rukojmi){
                    System.out.println("Povedlo se získat kámoše");
                }
            }
        });

        polda.start();
        zlocinec.start();
    }

    public static void waitOneSecond() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
