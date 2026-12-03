package p8;

import java.util.Scanner;

class Kasir {
    private double hargaBarang;
    private int jumlahBarang;
    private double diskon; // dalam persen

    // Hanya harga barang yang diketahui
    Kasir(double hargaBarang) {
        this(hargaBarang, 1, 0);
    }

    // Harga barang dan jumlah barang yang diketahui
    Kasir(double hargaBarang, int jumlahBarang) {
        this(hargaBarang, jumlahBarang, 0);
    }

    // Data lengkap: harga, jumlah, dan diskon
    Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    double hitungSubtotal() {
        return hargaBarang * jumlahBarang;
    }

    double hitungPotongan() {
        return hitungSubtotal() * diskon / 100;
    }

    double hitungTotal() {
        return hitungSubtotal() - hitungPotongan();
    }

    void cetakStruk() {
        System.out.println("\n===== STRUK =====");
        System.out.printf("Harga barang  : Rp %,.2f%n", hargaBarang);
        System.out.println("Jumlah barang : " + jumlahBarang);
        System.out.println("Diskon        : " + diskon + " %");
        System.out.printf("Subtotal      : Rp %,.2f%n", hitungSubtotal());
        System.out.printf("Potongan      : Rp %,.2f%n", hitungPotongan());
        System.out.printf("TOTAL BAYAR   : Rp %,.2f%n", hitungTotal());
    }
}

public class Soal4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Data yang diketahui:");
        System.out.println("1. Harga barang saja");
        System.out.println("2. Harga barang dan jumlah barang");
        System.out.println("3. Harga barang, jumlah barang, dan diskon");
        System.out.print("Pilih (1/2/3): ");
        int pilihan = input.nextInt();

        System.out.print("Harga barang  : ");
        double harga = input.nextDouble();

        Kasir kasir;
        switch (pilihan) {
            case 1:
                kasir = new Kasir(harga);
                break;
            case 2:
                System.out.print("Jumlah barang : ");
                int jumlah2 = input.nextInt();
                kasir = new Kasir(harga, jumlah2);
                break;
            case 3:
                System.out.print("Jumlah barang : ");
                int jumlah3 = input.nextInt();
                System.out.print("Diskon (%)    : ");
                double diskon = input.nextDouble();
                kasir = new Kasir(harga, jumlah3, diskon);
                break;
            default:
                System.out.println("Pilihan tidak valid.");
                return;
        }

        kasir.cetakStruk();
    }
}
