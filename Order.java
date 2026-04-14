import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private Customer customer;
    private List<MenuItem> items;
    private String status;

    public Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.status = "Pending";
    }

    // Getters
    public String getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public String getStatus() { return status; }
    public int getJumlahItem() { return items.size(); }

    public void tambahItem(MenuItem item) {
        if (item.isAvailable()) {
            items.add(item);
            item.kurangiStok();
            System.out.println("Item " + item.getNama() + " ditambahkan ke pesanan.");
        } else {
            System.out.println("Maaf, " + item.getNama() + " sudah habis.");
        }
    }

    public double hitungTotal() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.getHarga();
        }
        return total;
    }

    public void prosesOrder() {
        double total = hitungTotal();
        if (customer.bayar(total)) {
            this.status = "Selesai";
            // Poin bonus: 1 poin per 10000 rupiah
            customer.tambahPoin((int) (total / 10000));
            System.out.println("Order " + orderId + " berhasil diproses!");
        } else {
            this.status = "Gagal (Saldo Kurang)";
            System.out.println("Saldo tidak cukup untuk memproses order " + orderId);
        }
    }

    public void batalkanOrder() {
        this.status = "Dibatalkan";
        // Kembalikan stok
        for (MenuItem item : items) {
            item.tambahStok(1);
        }
        System.out.println("Order " + orderId + " telah dibatalkan.");
    }

    public void displayOrder() {
        System.out.println("\n========== STRUK ORDER: " + orderId + " ==========");
        System.out.println("Customer: " + customer.getNama());
        System.out.println("Status: " + status);
        System.out.println("Items:");
        for (MenuItem item : items) {
            System.out.println("- " + item.getNama() + " (" + item.getHarga() + ")");
        }
        System.out.println("Total: Rp" + hitungTotal());
        System.out.println("=============================================");
    }
}
