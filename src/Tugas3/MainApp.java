package Tugas3;

import java.util.Scanner;

/**
 * Kelas {@code MainApp} berfungsi sebagai titik masuk (entry point)
 * dari program catatan keuangan pribadi.
 * <p>
 * Pengguna dapat menambahkan transaksi, menampilkan daftar transaksi,
 * dan menghitung saldo akhir setelah pajak.
 * </p>
 *
 * <p><b>Fitur utama:</b></p>
 * <ul>
 *     <li>Input transaksi pemasukan dan pengeluaran</li>
 *     <li>Menampilkan daftar seluruh transaksi</li>
 *     <li>Menghitung saldo akhir setelah dikurangi pajak</li>
 * </ul>
 */
public class MainApp {

    /**
     * Metode utama yang menjalankan menu interaktif di console.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        FinanceManager financeManager = new FinanceManager();

        while (true) {
            System.out.println("\n=== Aplikasi Catatan Keuangan Pribadi ===");
            System.out.println("1. Tambah Transaksi");
            System.out.println("2. Tampilkan Transaksi");
            System.out.println("3. Hitung Saldo Akhir");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Masukkan jenis (income/expense): ");
                    String type = input.next();
                    System.out.print("Masukkan jumlah: ");
                    double amount = input.nextDouble();
                    financeManager.addTransaction(type, amount);
                    break;
                case 2:
                    financeManager.displayTransactions();
                    break;
                case 3:
                    System.out.println("Saldo akhir (setelah pajak): " +
                            financeManager.calculateBalance());
                    break;
                case 4:
                    System.out.println("Program selesai. Terima kasih!");
                    input.close();
                    return;
                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }
        }
    }
}
