package soal7;

public class Pesawat extends Kendaraan {
    public String nama;
    public String jenis;

    public Pesawat() {
        model = "737-800";
        nama = "Boeing";
        jenis = "Penumpang";
    }

    @Override
    public void informasi() {
        System.out.println("=== Pesawat ===");
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println();
    }
}
