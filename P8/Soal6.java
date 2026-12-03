package p8;

import java.util.Scanner;

class HasilRataRata {
    private int banyakData;
    private int total;
    private double rataRata;

    HasilRataRata(int banyakData, int total, double rataRata) {
        this.banyakData = banyakData;
        this.total = total;
        this.rataRata = rataRata;
    }

    void tampilkan() {
        System.out.println("Banyak data : " + banyakData);
        System.out.println("Jumlah      : " + total);
        System.out.println("Rata-rata   : " + rataRata);
    }
}

class DataNilai {
    private int[] nilai;

    DataNilai(int... nilai) {
        this.nilai = nilai;
    }

    HasilRataRata hitungRataRata() {
        int total = 0;
        for (int n : nilai) {
            total += n;
        }
        double rata = (double) total / nilai.length;
        return new HasilRataRata(nilai.length, total, rata);
    }
}

public class Soal6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Banyak nilai: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Banyak nilai harus lebih dari 0.");
            return;
        }

        int[] nilai = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nilai ke-" + (i + 1) + " : ");
            nilai[i] = input.nextInt();
        }

        DataNilai data = new DataNilai(nilai);
        HasilRataRata hasil = data.hitungRataRata();

        System.out.println();
        hasil.tampilkan();
    }
}
