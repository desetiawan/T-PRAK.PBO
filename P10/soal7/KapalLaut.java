package soal7;

public class KapalLaut extends Kendaraan {
    public String nama;
    public String jenis;

    public KapalLaut() {
        model = "Tipe 2000";
        nama = "KM Kelud";
        jenis = "Kapal Penumpang";
    }

    @Override
    public void informasi() {
        System.out.println("=== KapalLaut ===");
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println();
    }
}
