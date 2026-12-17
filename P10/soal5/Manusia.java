package soal5;

public class Manusia {
    protected String nama;
    protected int umur;

    public Manusia(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public String tampilkanInfo() {
        return "Nama          : " + nama + "\n"
             + "Umur          : " + umur;
    }
}
