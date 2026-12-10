package soal1;

public class Hewan {
    protected String jenis;
    protected String contoh;

    public Hewan(String jenis, String contoh) {
        this.jenis = jenis;
        this.contoh = contoh;
    }

    public void tampilJenis() {
        System.out.println("- " + jenis);
    }

    public void tampilContoh() {
        System.out.println("- " + jenis + ": " + contoh);
    }
}
