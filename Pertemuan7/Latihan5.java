package praktikum7;

class MatematikaRekursif {
    int faktorial(int n) {
        // Base case / kondisi berhenti
        if (n <= 1) {
            return 1;
        }
        // Recursive call
        return n * faktorial(n - 1);
    }
}

public class Latihan5 {
    public static void main(String[] args) {
        MatematikaRekursif mr = new MatematikaRekursif();
        int angka = 5;
        System.out.println("Faktorial dari " + angka + " adalah " + mr.faktorial(angka));
    }
}