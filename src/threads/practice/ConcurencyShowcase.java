package threads.practice;

public class ConcurencyShowcase {
    public static void unsafeTransfer(UnsafeBankAccount from, UnsafeBankAccount to, int amount) {
        if (from.getCastka() >= amount) {
            from.withdraw(amount);
            to.deposit(amount);
        }
    }

    public static void safeTransfer(SafeBankAccount from, SafeBankAccount to, int amount) {
        if (from.getCastka() >= amount) {
            from.withdraw(amount);
            to.deposit(amount);
        }
    }


    public static void main(String[] args) {
        UnsafeBankAccount b1 = new UnsafeBankAccount(1000);
        UnsafeBankAccount b2 = new UnsafeBankAccount(2000);

        SafeBankAccount sb1 = new SafeBankAccount(1000);
        SafeBankAccount sb2 = new SafeBankAccount(2000);

        System.out.println("total castka: " + (b1.getCastka() + b2.getCastka()));

        /*
        Thread t1 = new Thread(() -> aTonOfTransaction(b1, b2));
        Thread t2 = new Thread(() -> aTonOfTransaction(b1, b2));
        Thread t3 = new Thread(() -> aTonOfTransaction(b1, b2));
         */
        Thread t1 = new Thread(() -> aTonOfTransaction(sb1, sb2));
        Thread t2 = new Thread(() -> aTonOfTransaction(sb1, sb2));
        Thread t3 = new Thread(() -> aTonOfTransaction(sb1, sb2));

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }

        System.out.println("Total B1: " + b1.getCastka());
        System.out.println("Total B2: " + b2.getCastka());

        System.out.println("total castka: " + (b1.getCastka() + b2.getCastka()));
    }

    public static void aTonOfTransaction(UnsafeBankAccount a, UnsafeBankAccount b) {
        for (int i = 0; i < 1_000_000; i++) {
            if (Math.random() > 0.5d) {
                unsafeTransfer(a, b, 1);
            } else {
                unsafeTransfer(b, a, 1);
            }
        }
    }

    public static void aTonOfTransaction(SafeBankAccount a, SafeBankAccount b) {
        for (int i = 0; i < 1_000_000; i++) {
            if (Math.random() > 0.5d) {
                safeTransfer(a, b, 1);
            } else {
                safeTransfer(b, a, 1);
            }
        }
    }
}

class UnsafeBankAccount {
    public int getCastka() {
        return castka;
    }

    private int castka;

    public UnsafeBankAccount(int castka) {
        this.castka = castka;
    }

    public void deposit(int amount) {
        castka += amount;
    }

    public void withdraw(int amount) {
        castka -= amount;
    }
}

class SafeBankAccount {
    public int getCastka() {
        return castka;
    }

    private int castka;

    public SafeBankAccount(int castka) {
        this.castka = castka;
    }

    public synchronized void deposit(int amount) {
        castka += amount;
    }

    public synchronized void withdraw(int amount) {
        castka -= amount;
    }
}



