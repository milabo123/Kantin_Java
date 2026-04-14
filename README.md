# GarudaEats - Sistem Manajemen Kantin

Sistem ini adalah aplikasi berbasis Java yang mendemonstrasikan prinsip-prinsip Pemrograman Berorientasi Objek (OOP) untuk mengelola operasional kantin sederhana.

## Cara Menjalankan Program

### Persyaratan
- Java Development Kit (JDK) versi 8 atau lebih baru.

### Langkah-langkah
1.  **Buka Terminal atau Command Prompt** di folder project ini.
2.  **Kompilasi semua file Java**:
    ```bash
    javac *.java
    ```
3.  **Jalankan program utama**:
    ```bash
    java Main
    ```

---

## Penjelasan Struktur Kelas dan Fungsi

### 1. MenuItem.java
Kelas ini mewakili item makanan atau minuman yang dijual di kantin.
- **Fungsi Utama**: Menyimpan data dasar produk dan mengelola ketersediaan stok.
- **Fitur OOP**:
    - **Encapsulation**: Atribut `nama`, `harga`, `kategori`, dan `stok` bersifat private.
    - **Constructor Overloading**: Memungkinkan pembuatan menu dengan data lengkap atau data minimal (stok default 0).

### 2. Customer.java
Kelas ini mewakili pembeli yang berinteraksi dengan kantin.
- **Fungsi Utama**: Mengelola saldo uang, data identitas (NIM), dan pengumpulan poin loyalitas.
- **Fitur Utama**: Method `bayar()` untuk validasi saldo dan `topUpSaldo()` untuk menambah dana.

### 3. Order.java
Kelas ini bertindak sebagai perantara transaksi antara Customer dan Kantin.
- **Fungsi Utama**: Mencatat item yang dibeli, menghitung total harga, dan mengelola status pesanan (Pending/Selesai/Batal).
- **Logika Bisnis**: Mengurangi stok saat item ditambah ke order dan menambah poin customer saat transaksi berhasil.

### 4. Kantin.java
Kelas ini adalah otak dari sistem yang mengelola seluruh operasional.
- **Fungsi Utama**: Manajemen menu global, pencarian item, pembuatan order baru, dan pembuatan rekap keuangan.
- **Fitur Utama**: Method `tampilkanRekap()` yang menghitung seluruh pendapatan dari order yang berstatus "Selesai".

### 5. Main.java (Entry Point)
File ini berisi skenario demonstrasi sistem dengan alur sebagai berikut:
1.  **Inisialisasi**: Membuat objek `Kantin`.
2.  **Manajemen Menu**: Menambahkan 6 variasi menu awal ke sistem.
3.  **Manajemen User**: Mendaftarkan 2 customer simulasi (Budi & Ani).
4.  **Display**: Menampilkan menu yang tersedia saat ini.
5.  **Search**: Mencoba mencari menu berdasarkan nama.
6.  **Transaksi**: Melakukan 3 simulasi pembelian dengan logika pemotongan stok dan saldo secara otomatis.
7.  **Reporting**: Menampilkan ringkasan pendapatan kantin di akhir hari.

---

## Konsep OOP yang Diimplementasikan
- **Encapsulation**: Semua variabel diakses melalui getter/setter publik.
- **Constructor Overloading**: Mempermudah inisialisasi objek di kelas `MenuItem` dan `Customer`.
- **Single Responsibility**: Setiap kelas fokus pada satu tugas spesifik (contoh: `Order` tidak mengurus pembuatan saldo customer, hanya mengurus pemotongan saat bayar).
