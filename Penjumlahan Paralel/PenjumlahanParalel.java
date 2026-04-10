import java.util.Scanner;

class ParallelSum {

    // Shared resource
    private int totalSum = 0;

    // Method synchronized untuk menjaga thread safety
    public synchronized void addPartialSum(int partial) {
        totalSum += partial;
    }

    public int getTotalSum() {
        return totalSum;
    }
}

class SumTask extends Thread {

    private int start;
    private int end;
    private ParallelSum result;

    public SumTask(int start, int end, ParallelSum result) {
        this.start = start;
        this.end = end;
        this.result = result;
    }

    @Override
    public void run() {

        int partialSum = 0;

        // Hitung jumlah parsial
        for (int i = start; i <= end; i++) {
            partialSum += i;
        }

        // Menampilkan tugas thread
        System.out.println(
            Thread.currentThread().getName()
            + " menghitung dari "
            + start + " sampai " + end
        );

        // Menampilkan hasil parsial
        System.out.println(
            Thread.currentThread().getName()
            + " hasil parsial: "
            + partialSum
        );

        // Sinkronisasi penambahan hasil
        result.addPartialSum(partialSum);
    }
}

public class PenjumlahanParalel {

    public static void main(String[] args)
    throws InterruptedException {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah thread: ");
        int jumlahThread = input.nextInt();

        System.out.print("Masukkan angka akhir: ");
        int angkaAkhir = input.nextInt();

        ParallelSum total = new ParallelSum();

        Thread[] threads = new Thread[jumlahThread];

        int range = angkaAkhir / jumlahThread;

        int start = 1;

        // Membuat thread
        for (int i = 0; i < jumlahThread; i++) {

            int end;

            // Thread terakhir menangani sisa
            if (i == jumlahThread - 1) {
                end = angkaAkhir;
            } else {
                end = start + range - 1;
            }

            threads[i] =
                new SumTask(start, end, total);

            threads[i].setName(
                "Thread-" + (i + 1)
            );

            start = end + 1;
        }

        // Menjalankan thread
        for (int i = 0; i < jumlahThread; i++) {
            threads[i].start();
        }

        // Menunggu semua thread selesai
        for (int i = 0; i < jumlahThread; i++) {
            threads[i].join();
        }

        System.out.println(
            "\nHasil Akhir: "
            + total.getTotalSum()
        );
    }
}