# 💰 Aplikasi Catatan Keuangan Pribadi

## Deskripsi
Program ini adalah aplikasi **console sederhana** untuk mencatat transaksi keuangan pribadi.
Pengguna dapat menambah transaksi pemasukan (`income`) dan pengeluaran (`expense`),
melihat daftar transaksi, serta menghitung saldo akhir setelah dikenai pajak tetap.

## Struktur Program
Program ini terdiri dari tiga kelas utama:

| Kelas | Deskripsi |
|-------|------------|
| `MainApp` | Kelas utama yang menjalankan menu interaktif melalui console. |
| `FinanceManager` | Mengelola daftar transaksi, menghitung saldo, dan menerapkan refactoring. |
| `Transaction` | Menyimpan data setiap transaksi (jenis dan jumlah). |

## Fitur Refactoring
Program ini mengimplementasikan beberapa teknik **refactoring**:
1. **Encapsulate Field** – Melindungi atribut dengan akses `private`.
2. **Extract Class / Move Method** – Memisahkan logika transaksi ke kelas `Transaction`.
3. **Introduce Constant** – Menambahkan konstanta `TAX_RATE` untuk nilai pajak.
4. **Extract Method** – Memecah logika perhitungan saldo ke metode tersendiri.
5. **Inline Variable** – Menghapus variabel sementara yang tidak perlu.
6. **Rename Variable/Method** – Menyederhanakan penamaan agar lebih deskriptif.

## Fitur Aplikasi
✅ Tambah transaksi (pemasukan/pengeluaran)  
✅ Lihat daftar transaksi  
✅ Hitung saldo akhir (setelah pajak)  
✅ Menu interaktif di console

## Cara Menjalankan
1. Pastikan semua file berada dalam folder `Tugas3`:
2. Kompilasi program:
```bash
    javac Tugas3/*.java 
```
3. Jalankan program:
````bash 
    java Tugas3.MainApp
