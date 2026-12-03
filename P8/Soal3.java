package p8;

import java.util.Scanner;

class KonversiBiner {
    private int bilangan;

    KonversiBiner(int bilangan) {
        this.bilangan = bilangan;
    }

    String keBiner() {
        if (bilangan == 0) {
            return "0";
        }
        StringBuilder biner = new StringBuilder();
        int n = bilangan;
        while (n > 0) {
            biner.insert(0, n % 2);
            n = n / 2;
        }
        return biner.toString();
    }
}

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat (>= 0): ");
        int n = input.nextInt();

        if (n < 0) {
            System.out.println("Bilangan tidak boleh negatif.");
        } else {
            KonversiBiner k = new KonversiBiner(n);
            System.out.println("Bilangan biner dari " + n + " adalah " + k.keBiner());
        }
    }
}
