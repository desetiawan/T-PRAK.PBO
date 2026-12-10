package soal2;

public class Segitiga extends BangunDatar {
    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    protected double hitungLuas() {
        return 0.5 * alas * tinggi;
    }

    public void tampilLuas() {
        System.out.println("Alas          : " + alas);
        System.out.println("Tinggi        : " + tinggi);
        System.out.println("Luas segitiga : " + hitungLuas());
    }
}
