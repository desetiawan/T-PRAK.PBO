package soal4;

public class Manusia {
    protected String nama;
    protected int umur;

    public Manusia(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public String tampilkanInfo() {
        return "Nama          : " + nama + "\n"
             + "Umur          : " + umur;
    }
}
