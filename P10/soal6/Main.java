package soal6;

public class Main {
    public static void main(String[] args) {
        Manusia mhs = new Mahasiswa("Andi", 20, "5520122001", "Teknik Informatika");
        Manusia dsn = new Dosen("Budi", 40, "0412038001", "Pemrograman Java");

        System.out.println("=== Mahasiswa ===");
        System.out.println(mhs.tampilkanInfo());
        System.out.println();
        System.out.println("=== Dosen ===");
        System.out.println(dsn.tampilkanInfo());

        // Ubah data lewat setter, baca lewat getter
        mhs.setUmur(21);
        System.out.println();
        System.out.println("Umur " + mhs.getNama() + " sekarang: " + mhs.getUmur());
    }
}
