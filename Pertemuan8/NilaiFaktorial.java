package praktikum8;

import java.util.Scanner;

class Faktorial {
    long hitungFaktorial(int n) {
        long hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }
}

public class NilaiFaktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Faktorial f = new Faktorial();

        System.out.print("Masukkan bilangan bulat: ");
        int n = input.nextInt();

        System.out.println("Faktorial dari " + n + " adalah: " + f.hitungFaktorial(n));
        input.close();
    }
}
