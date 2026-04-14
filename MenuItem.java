public class MenuItem {
    private String nama;
    private double harga;
    private String kategori;
    private int stok;

    // Constructor 1: Lengkap
    public MenuItem(String nama, double harga, String kategori, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
        this.stok = stok;
    }

    // Constructor 2: Overloading (Default stok 0, kategori Umum)
    public MenuItem(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = "Umum";
        this.stok = 0;
    }

    // Getters
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public String getKategori() { return kategori; }
    public int getStok() { return stok; }

    // Setters & Logic
    public void setHarga(double hargaBaru) {
        this.harga = hargaBaru;
    }

    public void tambahStok(int jumlah) {
        this.stok += jumlah;
    }

    public void kurangiStok() {
        if (stok > 0) {
            this.stok--;
        }
    }

    public boolean isAvailable() {
        return stok > 0;
    }

    public void displayInfo() {
        System.out.println("- " + nama + " (" + kategori + ") - Rp" + harga + " [Stok: " + stok + "]");
    }
}