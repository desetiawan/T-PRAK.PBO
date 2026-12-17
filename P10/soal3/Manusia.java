package soal3;

public class Manusia {
    public String nama;
    public int umur;

    public Manusia(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public String tampilkanInfo() {
        return "Nama          : " + nama + "\n"
             + "Umur          : " + umur;
    }
}
