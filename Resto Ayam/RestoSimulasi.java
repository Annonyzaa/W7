class Resto {

    private int chickenStock = 100;

    // Method synchronized agar hanya satu thread
    // yang dapat mengakses method ini dalam satu waktu
    public synchronized void serveCustomer(String cashierName) {

        // Critical Section dimulai
        if (chickenStock > 0) {

            try {
                Thread.sleep(100);
                // Simulasi waktu pelayanan pelanggan
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            chickenStock--;
            // Operasi pengurangan stok sekarang aman (thread-safe)

            System.out.println(
                cashierName +
                " berhasil menjual 1 ayam. Sisa stok: " +
                chickenStock
            );

        } else {

            System.out.println(
                cashierName +
                " gagal: Stok Habis!"
            );

        }
        // Critical Section selesai
    }

    // Method synchronized untuk menjaga konsistensi data
    public synchronized int getRemainingStock() {
        return chickenStock;
    }
}

public class RestoSimulasi {

    public static void main(String[] args)
    throws InterruptedException {

        Resto ayamJuicyLuicyGallagher = new Resto();

        Runnable task = () -> {

            for (int i = 0; i < 40; i++) {

                ayamJuicyLuicyGallagher
                    .serveCustomer(
                        Thread.currentThread().getName()
                    );

            }

        };

        Thread kasir1 =
            new Thread(task, "Kasir-A");

        Thread kasir2 =
            new Thread(task, "Kasir-B");

        Thread kasir3 =
            new Thread(task, "Kasir-C");

        kasir1.start();
        kasir2.start();
        kasir3.start();

        kasir1.join();
        kasir2.join();
        kasir3.join();

        System.out.println(
            "--- HASIL AKHIR STOK: "
            + ayamJuicyLuicyGallagher
                .getRemainingStock()
            + " ---"
        );
    }
}