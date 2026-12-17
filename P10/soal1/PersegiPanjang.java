package soal1;

public class PersegiPanjang extends Bentuk {
    private final double panjang;
    private final double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }
}
