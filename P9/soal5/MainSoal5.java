package soal5;

public class MainSoal5 {
    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games games = new Games("The Last of Us", "Neil Druckmann");

        System.out.println("=== Info Komik ===");
        komik.getInfoProduk();

        System.out.println();
        System.out.println("=== Info Games ===");
        games.getInfoProduk();
    }
}
