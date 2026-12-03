package p8;

class Barisan {
    // Array dikirim sebagai referensi (pass-by-reference), sehingga
    // perubahan isi array di dalam method terlihat juga di pemanggil.
    void isiBarisan(int[] data, int awal) {
        data[0] = awal;
        for (int i = 1; i < data.length; i++) {
            data[i] = data[i - 1] * 2;
        }
    }

    void tampilkan(int[] data) {
        System.out.print("{");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i]);
            if (i < data.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}

public class Soal7 {
    public static void main(String[] args) {
        int[] deret = new int[5];   // masih kosong: {0, 0, 0, 0, 0}
        Barisan barisan = new Barisan();

        barisan.isiBarisan(deret, 6);   // diisi lewat referensi

        System.out.print("Barisan angka: ");
        barisan.tampilkan(deret);
    }
}
