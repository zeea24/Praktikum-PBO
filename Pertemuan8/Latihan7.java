package praktikum8;

class DeretAngka {
    int[] angka;

    DeretAngka(int[] angka) {
        this.angka = angka;
    }
}

class GeneratorDeret {
    // Mengisi array di dalam objek yang direferensikan
    void isiDeret(DeretAngka target, int nilaiAwal, int pengali) {
        for (int i = 0; i < target.angka.length; i++) {
            if (i == 0) {
                target.angka[i] = nilaiAwal;
            } else {
                target.angka[i] = target.angka[i - 1] * pengali;
            }
        }
    }
}

public class Latihan7 {
    public static void main(String[] args) {
        DeretAngka deret = new DeretAngka(new int[5]);
        GeneratorDeret gen = new GeneratorDeret();

        gen.isiDeret(deret, 6, 2);

        System.out.print("Barisan angka: {");
        for (int i = 0; i < deret.angka.length; i++) {
            System.out.print(deret.angka[i]);
            if (i < deret.angka.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}
