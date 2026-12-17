package soal1;

public class Main {
    public static void main(String[] args) {
        Bentuk[] daftar = {
            new PersegiPanjang(10, 5),
            new BujurSangkar(6),
            new Segitiga(8, 4),
            new Lingkaran(7)
        };

        for (Bentuk b : daftar) {
            System.out.printf("Luas %-15s = %.2f%n", b.getClass().getSimpleName(), b.luas());
        }
    }
}
