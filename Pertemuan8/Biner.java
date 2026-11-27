package praktikum8;

import java.util.Scanner;

class KonversiBiner {
    String keBiner(int angka) {
        if (angka == 0) {
            return "0";
        }
        StringBuilder biner = new StringBuilder();
        int temp = angka;
        while (temp > 0) {
            biner.insert(0, temp % 2);
            temp /= 2;
        }
        return biner.toString();
    }
}

public class Biner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        KonversiBiner kb = new KonversiBiner();

        System.out.print("Masukkan bilangan bulat desimal: ");
        int angka = input.nextInt();

        System.out.println("Biner dari " + angka + " adalah: " + kb.keBiner(angka));
        input.close();
    }    
}
