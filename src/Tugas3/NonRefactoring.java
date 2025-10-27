package Tugas3;

import java.util.ArrayList;
import java.util.Scanner;

public class NonRefactoring {
    public static void main(String[] args) {
        //1
        ArrayList<String> type = new ArrayList<>();
        ArrayList<Double> amount = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        //2
        double totalIncome = 0;
        double totalExpense = 0;
        double balance = 0;

        while (true) {
            System.out.println("=== Aplikasi Catatan Keuangan ===");
            System.out.println("1. Tambah Transaksi");
            System.out.println("2. Tampilkan Transaksi");
            System.out.println("3. Hitung Saldo Akhir");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Masukkan jenis (income/expense): ");
                String t = input.next();
                System.out.print("Masukkan jumlah: ");
                double a = input.nextDouble();
                type.add(t);
                amount.add(a);

                if (t.equalsIgnoreCase("income")) {
                    totalIncome = totalIncome + a;
                } else if (t.equalsIgnoreCase("expense")) {
                    totalExpense = totalExpense + a;
                }
            } else if (choice == 2) {
                System.out.println("--- Daftar Transaksi ---");
                for (int i = 0; i < type.size(); i++) {
                    System.out.println(type.get(i) + " : " + amount.get(i));
                }
            } else if (choice == 3) {
                //3 Extract Method
                balance = totalIncome - totalExpense;
                System.out.println("Saldo akhir: " + balance);
            } else if (choice == 4) {
                System.out.println("Program selesai.");
                break;
            }
        }
        input.close();
    }
}
