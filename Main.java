public class Main {
    public static void main(String[] args) {
        // 1. Inisialisasi Kantin
        Kantin kantinKu = new Kantin("GarudaEats");

        // 2. Tambah Menu (min. 6 item)
        kantinKu.tambahMenu(new MenuItem("Nasi Goreng", 20000, "Makanan", 10));
        kantinKu.tambahMenu(new MenuItem("Ayam Bakar", 25000, "Makanan", 5));
        kantinKu.tambahMenu(new MenuItem("Es Teh Manis", 5000, "Minuman", 20));
        kantinKu.tambahMenu(new MenuItem("Jus Jeruk", 10000, "Minuman", 15));
        kantinKu.tambahMenu(new MenuItem("Sate Ayam", 22000, "Makanan", 8));
        kantinKu.tambahMenu(new MenuItem("Kopi Hitam", 7000, "Minuman", 30));

        // 3. Buat Customer (min. 2)
        Customer budi = new Customer("Budi", "123456", 100000);
        Customer ani = new Customer("Ani", "654321", 50000);

        // 4. Tampilkan Menu
        kantinKu.tampilkanMenuTersedia();

        // 5. Cari Menu
        System.out.println("\n--- Fitur Cari Menu ---");
        MenuItem cari = kantinKu.cariMenuByNama("Ayam Bakar");
        if (cari != null) {
            System.out.print("Ditemukan: ");
            cari.displayInfo();
        }

        // 6. Buat dan Proses Order (min. 3)
        System.out.println("\n--- Memulai Transaksi ---");

        // Order 1: Budi beli Nasi Goreng dan Es Teh
        Order order1 = kantinKu.buatOrder("ORD-001", budi);
        order1.tambahItem(kantinKu.cariMenuByNama("Nasi Goreng"));
        order1.tambahItem(kantinKu.cariMenuByNama("Es Teh Manis"));
        kantinKu.selesaikanOrder(order1);
        order1.displayOrder();

        // Order 2: Ani beli Ayam Bakar dan Jus Jeruk
        Order order2 = kantinKu.buatOrder("ORD-002", ani);
        order2.tambahItem(kantinKu.cariMenuByNama("Ayam Bakar"));
        order2.tambahItem(kantinKu.cariMenuByNama("Jus Jeruk"));
        kantinKu.selesaikanOrder(order2);
        order2.displayOrder();

        // Order 3: Budi beli lagi Sate Ayam
        Order order3 = kantinKu.buatOrder("ORD-003", budi);
        order3.tambahItem(kantinKu.cariMenuByNama("Sate Ayam"));
        kantinKu.selesaikanOrder(order3);
        order3.displayOrder();

        // 7. Tampilkan Rekap
        kantinKu.tampilkanRekap();

        // Tampilkan info customer akhir
        System.out.println("\n--- Informasi Customer Setelah Transaksi ---");
        budi.displayInfo();
        ani.displayInfo();
    }
}

