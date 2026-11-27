package praktikum7;
import java.util.Scanner;

class TebakLahir {
    int hitungKodeLahir(int bulan, int tanggal) {
        int hasil = (bulan * 2) + 5;
        hasil = hasil * 50;
        hasil = hasil + tanggal;
        hasil = hasil - 250;
        return hasil;
    }
}

public class trikTebak {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TebakLahir trik = new TebakLahir();

        System.out.print("Masukkan bulan lahir (1-12): ");
        int bulan = input.nextInt();

        System.out.print("Masukkan tanggal lahir (1-31): ");
        int tanggal = input.nextInt();

        int hasilAkhir = trik.hitungKodeLahir(bulan, tanggal);
        System.out.println("Hasil akhir: " + hasilAkhir);
        input.close();
    }
}
