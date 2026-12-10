package soal6;

public class MainSoal6 {
    public static void main(String[] args) {
        Komik komik = new Komik(192, "Naruto", "Masashi Kishimoto");
        Games games = new Games(15, "The Last of Us", "Neil Druckmann");

        System.out.println("=== Info Komik ===");
        komik.getInfoProduk();

        System.out.println();
        System.out.println("=== Info Games ===");
        games.getInfoProduk();
    }
}
