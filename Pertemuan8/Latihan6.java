package praktikum8;

class KumpulanNilai {
    double[] data;
    double rataRata;

    KumpulanNilai(double[] data) {
        this.data = data;
    }

    KumpulanNilai(double rataRata) {
        this.rataRata = rataRata;
    }

    // Method yang mengembalikan objek KumpulanNilai berisi rata-rata
    KumpulanNilai hitungRataRata() {
        double jumlah = 0;
        for (double nilai : data) {
            jumlah += nilai;
        }
        double avg = (data.length > 0) ? (jumlah / data.length) : 0;
        return new KumpulanNilai(avg);
    }
}

public class Latihan6 {
    public static void main(String[] args) {
        double[] nilaiMahasiswa = {80.0, 85.5, 90.0, 78.5};
        KumpulanNilai inputNilai = new KumpulanNilai(nilaiMahasiswa);

        KumpulanNilai hasilObjek = inputNilai.hitungRataRata();
        System.out.println("Rata-rata nilai: " + hasilObjek.rataRata);
    }
}
