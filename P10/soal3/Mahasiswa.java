package soal3;

public class Mahasiswa extends Manusia {
    private final String npm;
    private final String prodi;

    public Mahasiswa(String nama, int umur, String npm, String prodi) {
        super(nama, umur);
        this.npm = npm;
        this.prodi = prodi;
    }

    @Override
    public String tampilkanInfo() {
        return "Nama          : " + nama + "\n"
             + "Umur          : " + umur + "\n"
             + "NPM           : " + npm + "\n"
             + "Program Studi : " + prodi;
    }
}
