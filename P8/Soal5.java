package p8;

class PersegiPanjang {
    private int panjang;
    private int lebar;

    PersegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    int hitungLuas() {
        return panjang * lebar;
    }

    // Objek PersegiPanjang (bidang putih) dikirim sebagai parameter
    int hitungLuasHitam(PersegiPanjang bidangPutih) {
        return this.hitungLuas() - bidangPutih.hitungLuas();
    }
}

public class Soal5 {
    public static void main(String[] args) {
        PersegiPanjang luar = new PersegiPanjang(10, 5);  // bidang besar 10 x 5
        PersegiPanjang dalam = new PersegiPanjang(8, 4);  // bidang putih 8 x 4

        System.out.println("Luas bidang luar  : " + luar.hitungLuas());
        System.out.println("Luas bidang putih : " + dalam.hitungLuas());
        System.out.println("Luas bidang hitam : " + luar.hitungLuasHitam(dalam));
    }
}
