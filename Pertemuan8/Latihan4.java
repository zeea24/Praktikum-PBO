package praktikum8;

class Kasir {
    double hargaBarang;
    int jumlahBarang;
    double diskonPersen;

    // 1. Hanya harga barang
    Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskonPersen = 0;
    }

    // 2. Harga barang dan jumlah barang
    Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskonPersen = 0;
    }

    // 3. Data lengkap (harga, jumlah, diskon %)
    Kasir(double hargaBarang, int jumlahBarang, double diskonPersen) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskonPersen = diskonPersen;
    }

    double hitungTotal() {
        double subtotal = hargaBarang * jumlahBarang;
        double potongan = subtotal * (diskonPersen / 100.0);
        return subtotal - potongan;
    }

    void tampilkanStruk(String label) {
        System.out.println("=== " + label + " ===");
        System.out.println("Harga Satuan : " + hargaBarang);
        System.out.println("Jumlah       : " + jumlahBarang);
        System.out.println("Diskon       : " + diskonPersen + "%");
        System.out.println("Total Bayar  : " + hitungTotal());
        System.out.println();
    }
}

public class Latihan4 {
    public static void main(String[] args) {
        Kasir k1 = new Kasir(15000);
        Kasir k2 = new Kasir(15000, 3);
        Kasir k3 = new Kasir(15000, 3, 20);

        k1.tampilkanStruk("Transaksi 1 (Harga Saja)");
        k2.tampilkanStruk("Transaksi 2 (Harga & Jumlah)");
        k3.tampilkanStruk("Transaksi 3 (Data Lengkap)");
    }
}
