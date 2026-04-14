import java.util.ArrayList;
import java.util.List;

public class Kantin {
    private String namaKantin;
    private List<MenuItem> daftarMenu;
    private List<Order> daftarOrder;

    public Kantin(String nama) {
        this.namaKantin = nama;
        this.daftarMenu = new ArrayList<>();
        this.daftarOrder = new ArrayList<>();
    }

    public String getNamaKantin() { return namaKantin; }

    public int getTotalOrderSelesai() {
        int count = 0;
        for (Order o : daftarOrder) {
            if (o.getStatus().equals("Selesai")) count++;
        }
        return count;
    }

    public void tambahMenu(MenuItem item) {
        daftarMenu.add(item);
    }

    public void tampilkanMenuTersedia() {
        System.out.println("\n--- DAFTAR MENU TERSEDIA - " + namaKantin + " ---");
        for (MenuItem item : daftarMenu) {
            if (item.isAvailable()) {
                item.displayInfo();
            }
        }
    }

    public void tampilkanMenuByKategori(String kategori) {
        System.out.println("\n--- MENU KATEGORI: " + kategori + " ---");
        for (MenuItem item : daftarMenu) {
            if (item.getKategori().equalsIgnoreCase(kategori)) {
                item.displayInfo();
            }
        }
    }

    public MenuItem cariMenuByNama(String nama) {
        for (MenuItem item : daftarMenu) {
            if (item.getNama().equalsIgnoreCase(nama)) {
                return item;
            }
        }
        return null;
    }

    public Order buatOrder(String orderId, Customer customer) {
        Order newOrder = new Order(orderId, customer);
        daftarOrder.add(newOrder);
        return newOrder;
    }

    public void selesaikanOrder(Order order) {
        order.prosesOrder();
    }

    public void tampilkanRekap() {
        double totalPendapatan = 0;
        System.out.println("\n========== REKAP HARIAN KANTIN: " + namaKantin + " ==========");
        System.out.println("Total Order Berhasil: " + getTotalOrderSelesai());
        for (Order o : daftarOrder) {
            if (o.getStatus().equals("Selesai")) {
                totalPendapatan += o.hitungTotal();
            }
        }
        System.out.println("Total Pendapatan: Rp" + totalPendapatan);
        System.out.println("==================================================");
    }
}
