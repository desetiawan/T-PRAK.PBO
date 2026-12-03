package p8;

import java.util.Scanner;

class Faktorial {
    private int angka;

    Faktorial(int angka) {
        this.angka = angka;
    }

    long hitung() {
        long hasil = 1;
        for (int i = 2; i <= angka; i++) {
            hasil *= i;
        }
        return hasil;
    }
}

public class Soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat (0 - 20): ");
        int n = input.nextInt();

        if (n < 0 || n > 20) {
            System.out.println("Masukkan bilangan antara 0 sampai 20.");
        } else {
            Faktorial f = new Faktorial(n);
            System.out.println(n + "! = " + f.hitung());
        }
    }
}
