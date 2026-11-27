package praktikum7;

class TeksSumpahPemuda {
    TeksSumpahPemuda() {
        System.out.println("Kami putra dan putri Indonesia");
    }

    void tampilkanTigaSumpah() {
        System.out.println("1. Mengaku bertumpah darah yang satu, tanah air Indonesia.");
        System.out.println("2. Mengaku berbangsa yang satu, bangsa Indonesia.");
        System.out.println("3. Menjunjung bahasa persatuan, bahasa Indonesia.");
    }
}

public class sumpahPemuda {
    public static void main(String[] args) {
        TeksSumpahPemuda sp = new TeksSumpahPemuda();
        sp.tampilkanTigaSumpah();
    }
}
