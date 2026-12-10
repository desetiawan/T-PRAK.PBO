package soal3;

public class MainSoal3 {
    public static void main(String[] args) {
        Kubus kubus = new Kubus();
        kubus.setSisi(5);

        System.out.println("Sisi kubus   : " + kubus.getSisi());
        System.out.println("Volume kubus : " + kubus.hitungVolume());
    }
}
