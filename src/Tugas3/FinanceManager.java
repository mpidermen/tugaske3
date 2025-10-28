package Tugas3;

import java.util.ArrayList;

/**
 * Kelas {@code FinanceManager} digunakan untuk mengelola data keuangan berupa
 * transaksi pemasukan (income) dan pengeluaran (expense).
 * <p>
 * Program ini juga menghitung saldo akhir setelah dikenai pajak menggunakan
 * konstanta {@code TAX_RATE}.
 * </p>
 *
 * <p><b>Refactoring yang diterapkan:</b></p>
 * <ul>
 *     <li>Extract Class / Move Method</li>
 *     <li>Introduce Constant</li>
 *     <li>Extract Method</li>
 *     <li>Inline Variable</li>
 *     <li>Rename Variable</li>
 * </ul>
 */
public class FinanceManager {

    /** Pajak tetap yang dikenakan terhadap saldo akhir. */
    private static final double TAX_RATE = 0.02; // 5 Introduce Constant

    /** Daftar transaksi yang tersimpan. */
    private ArrayList<Transaction> transactions = new ArrayList<>();

    /** Total pendapatan. */
    private double totalIncome = 0;

    /** Total pengeluaran. */
    private double totalExpense = 0;

    /**
     * Menambahkan transaksi baru ke dalam daftar.
     *
     * @param type   Jenis transaksi ("income" atau "expense")
     * @param amount Jumlah nominal transaksi
     */
    public void addTransaction(String type, double amount) {
        transactions.add(new Transaction(type, amount));

        // Rename Variable dan Inline Variable diterapkan di sini
        if (type.equalsIgnoreCase("income")) {
            totalIncome += amount;
        } else if (type.equalsIgnoreCase("expense")) {
            totalExpense += amount;
        }
    }

    /**
     * Menampilkan seluruh transaksi yang tersimpan di daftar.
     */
    public void displayTransactions() {
        System.out.println("\n--- Daftar Transaksi ---");
        for (Transaction t : transactions) {
            System.out.println("[" + t.getDate() + "] " + t.getType() + " : " + t.getAmount());
        }
    }

    /**
     * Menghitung saldo akhir setelah dikurangi pajak.
     *
     * @return Nilai saldo bersih (net balance)
     */
    public double calculateBalance() {
        // 6 Inline Variable
        double balance = totalIncome - totalExpense;
        return balance - (balance * TAX_RATE);
    }
}
