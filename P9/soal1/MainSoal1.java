package soal1;

public class MainSoal1 {
    public static void main(String[] args) {
        Hewan[] daftarHewan = {
            new HewanBerkakiDua(),
            new HewanBerkakiEnam(),
            new HewanBerkakiEmpat(),
            new HewanBerkakiDelapan()
        };

        System.out.println("Macam-macam hewan:");
        for (Hewan hewan : daftarHewan) {
            hewan.tampilJenis();
        }

        System.out.println("Contoh hewan:");
        for (Hewan hewan : daftarHewan) {
            hewan.tampilContoh();
        }
    }
}
