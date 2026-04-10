class Account {
    int balance = 150;
}

public class TransferFulus {
    public static void main(String[] args) throws InterruptedException {

        Account acc1 = new Account();
        Account acc2 = new Account();

        // Thread 1: Transfer dari acc1 ke acc2
        Thread t1 = new Thread(() -> {

            synchronized (acc1) { 
                // Mengunci resource acc1 agar tidak digunakan thread lain

                System.out.println("Thread 1 mengunci acc1");

                try {
                    Thread.sleep(100);
                    // Memberikan jeda simulasi proses
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                synchronized (acc2) { 
                    // Mengunci resource acc2 setelah acc1

                    System.out.println("Thread 1 mengunci acc2");

                    acc2.balance += acc1.balance;
                    // Transfer saldo dari acc1 ke acc2
                }
            }
        });

        // Thread 2: Transfer dari acc2 ke acc1
        Thread t2 = new Thread(() -> {

            synchronized (acc1) { 
                // PERBAIKAN:
                // Sekarang urutan lock sama dengan Thread 1

                System.out.println("Thread 2 mengunci acc1");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                synchronized (acc2) {

                    System.out.println("Thread 2 mengunci acc2");

                    acc1.balance += acc2.balance;
                }
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("--- HASIL AKHIR ---");

        System.out.println("Saldo Akhir acc1: " + acc1.balance);

        System.out.println("Saldo Akhir acc2: " + acc2.balance);
    }
}