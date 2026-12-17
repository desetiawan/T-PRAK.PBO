package soal7;

public class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    public Mobil() {
        model = "Avanza";
        nama = "Toyota";
        jenis = "MPV";
    }

    @Override
    public void informasi() {
        System.out.println("=== Mobil ===");
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println();
    }
}
