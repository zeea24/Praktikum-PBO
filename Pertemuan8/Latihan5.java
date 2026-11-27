package praktikum8;

class Persegi {
    int lebar;
    int tinggi;

    Persegi(int lebar, int tinggi) {
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    int hitungLuas() {
        return lebar * tinggi;
    }
}

class HitungBidangHitam {
    // Menerima dua objek Persegi sebagai parameter
    int luasHitam(Persegi luar, Persegi dalam) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }
}

public class Latihan5 {
    public static void main(String[] args) {
        Persegi areaLuar = new Persegi(10, 5);
        Persegi areaDalam = new Persegi(8, 4);

        HitungBidangHitam kalkulator = new HitungBidangHitam();
        int hasil = kalkulator.luasHitam(areaLuar, areaDalam);

        System.out.println("Luas area luar  : " + areaLuar.hitungLuas());
        System.out.println("Luas area dalam : " + areaDalam.hitungLuas());
        System.out.println("Luas bidang hitam: " + hasil);
    }
}
