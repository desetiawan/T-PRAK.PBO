package soal7;

public class Main {
    public Main() {
        Kendaraan[] daftar = {new Mobil(), new Pesawat(), new KapalLaut()};
        for (Kendaraan k : daftar) {
            k.informasi();
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}
