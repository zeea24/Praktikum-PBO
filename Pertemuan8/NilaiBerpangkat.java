package praktikum8;

import java.util.Scanner;

class Pangkat {
    double hitungPangkat(double basis, int eksponen) {
        double hasil = 1;
        if (eksponen >= 0) {
            for (int i = 1; i <= eksponen; i++) {
                hasil *= basis;
            }
        } else {
            for (int i = 1; i <= -eksponen; i++) {
                hasil *= basis;
            }
            hasil = 1.0 / hasil;
        }
        return hasil;
    }
}

public class NilaiBerpangkat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Pangkat p = new Pangkat();

        System.out.print("Masukkan angka basis: ");
        double basis = input.nextDouble();

        System.out.print("Masukkan pangkat: ");
        int eksponen = input.nextInt();

        System.out.println("Hasil " + basis + "^" + eksponen + " = " + p.hitungPangkat(basis, eksponen));
        input.close();
    }
}
