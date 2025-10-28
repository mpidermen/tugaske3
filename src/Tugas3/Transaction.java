package Tugas3;
import java.time.LocalDate;
/**
 * Kelas {@code Transaction} merepresentasikan satu transaksi keuangan sederhana.
 * Setiap transaksi memiliki tipe (misalnya "Deposit" atau "Withdraw")
 * dan jumlah nominalnya.
 *
 * <p>Contoh penggunaan:</p>
 * <pre>
 *     Transaction t = new Transaction("Deposit", 50000);
 *     System.out.println(t.getType());   // Output: Deposit
 *     System.out.println(t.getAmount()); // Output: 50000.0
 * </pre>
 */
public class Transaction {

    /**
     * Jenis transaksi, misalnya "Deposit" atau "Withdraw".
     */
    private String type;

    /**
     * Jumlah nominal transaksi.
     */
    private double amount;
    private LocalDate date;

    /**
     * Konstruktor untuk membuat objek {@code Transaction} baru.
     *
     * @param type   jenis transaksi
     * @param amount jumlah nominal transaksi
     */
    public Transaction(String type, LocalDate date, double amount) {
        this.type = type;
        this.date = date;
        this.amount = amount;
    }

    /**
     * Mengembalikan jenis transaksi.
     *
     * @return tipe transaksi (misalnya "Deposit")
     */
    public String getType() {
        return type;
    }

    /**
     * Mengembalikan jumlah nominal transaksi.
     *
     * @return jumlah nominal transaksi
     */
    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }
}


