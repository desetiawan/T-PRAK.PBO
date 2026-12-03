package p8;

import java.util.Scanner;

class Perpangkatan {
    private int basis;
    private int pangkat;

    Perpangkatan(int basis, int pangkat) {
        this.basis = basis;
        this.pangkat = pangkat;
    }

    long hitung() {
        long hasil = 1;
        for (int i = 1; i <= pangkat; i++) {
            hasil *= basis;
        }
        return hasil;
    }
}

public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan dasar : ");
        int basis = input.nextInt();
        System.out.print("Masukkan pangkat        : ");
        int pangkat = input.nextInt();

        if (pangkat < 0) {
            System.out.println("Pangkat harus bilangan bulat tidak negatif.");
        } else {
            Perpangkatan p = new Perpangkatan(basis, pangkat);
            System.out.println(basis + " pangkat " + pangkat + " = " + p.hitung());
        }
    }
}
