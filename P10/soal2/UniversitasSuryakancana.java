package soal2;

public class UniversitasSuryakancana implements DataUniversitas {
    @Override
    public String getNama() {
        return "Universitas Suryakancana";
    }

    @Override
    public String getAlamat() {
        return "Pasir Gede";
    }

    @Override
    public String getTelepon() {
        return "08123-3210-3123";
    }

    @Override
    public String getProvinsi() {
        return "Jawa Barat";
    }

    @Override
    public String getNegara() {
        return "Indonesia";
    }

    @Override
    public void tampilkanData() {
        String garis = "----------------------------------------------";
        System.out.println(garis);
        System.out.println("           Data Universitas Cianjur");
        System.out.println(garis);
        baris("Nama Universitas", getNama());
        baris("Alamat", getAlamat());
        baris("Telepon", getTelepon());
        baris("Provinsi", getProvinsi());
        baris("Negara", getNegara());
        System.out.println(garis);
    }

    private void baris(String label, String nilai) {
        System.out.printf("%-18s : %s%n", label, nilai);
    }
}
