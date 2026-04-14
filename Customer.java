public class Customer {
    private String nama;
    private String nim;
    private double saldo;
    private int poin;

    // Constructor 1: Lengkap
    public Customer(String nama, String nim, double saldo) {
        this.nama = nama;
        this.nim = nim;
        this.saldo = saldo;
        this.poin = 0;
    }

    // Constructor 2: Overloading (Default saldo 0)
    public Customer(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
        this.saldo = 0;
        this.poin = 0;
    }

    // Getters
    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public double getSaldo() { return saldo; }
    public int getPoin() { return poin; }

    // Logic Methods
    public void topUpSaldo(double jumlah) {
        if (jumlah > 0) {
            this.saldo += jumlah;
            System.out.println("Top up berhasil! Saldo " + nama + " saat ini: Rp" + saldo);
        }
    }

    public boolean bayar(double jumlah) {
        if (saldo >= jumlah) {
            this.saldo -= jumlah;
            return true;
        }
        return false;
    }

    public void tambahPoin(int poinBaru) {
        this.poin += poinBaru;
    }

    public void displayInfo() {
        System.out.println("Customer: " + nama + " (" + nim + ") | Saldo: Rp" + saldo + " | Poin: " + poin);
    }
}
