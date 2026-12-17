package soal6;

public class Dosen extends Manusia {
    private final String nidn;
    private final String mataKuliah;

    public Dosen(String nama, int umur, String nidn, String mataKuliah) {
        super(nama, umur);
        this.nidn = nidn;
        this.mataKuliah = mataKuliah;
    }

    @Override
    public String tampilkanInfo() {
        return "Nama          : " + nama + "\n"
             + "Umur          : " + umur + "\n"
             + "NIDN          : " + nidn + "\n"
             + "Mata Kuliah   : " + mataKuliah;
    }
}
