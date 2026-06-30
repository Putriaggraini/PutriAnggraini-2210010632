package bagian1.array;

public class LatihanMandiriArray {
    public static void main(String[] args) {
        latihanSuhuHarian();
        System.out.println();
        latihanNamaHari();
        System.out.println();
        latihanHitungGenap();
    }

    private static void latihanSuhuHarian() {
        double[] suhu = {30.5, 28.0, 33.2, 27.8, 31.1, 29.4};
        double tertinggi = suhu[0];
        double terendah = suhu[0];

        for (double s : suhu) {
            if (s > tertinggi) {
                tertinggi = s;
            }
            if (s < terendah) {
                terendah = s;
            }
        }

        System.out.println("== Latihan 1: Suhu Harian ==");
        System.out.println("Suhu tertinggi: " + tertinggi);
        System.out.println("Suhu terendah : " + terendah);
    }

    private static void latihanNamaHari() {
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat"};

        System.out.println("== Latihan 2: Nama Hari Lebih Dari 5 Huruf ==");
        for (String h : hari) {
            if (h.length() > 5) {
                System.out.println(h);
            }
        }
    }

    private static void latihanHitungGenap() {
        int[] angka = {4, 8, 15, 16, 23, 42};
        int jumlahGenap = 0;

        for (int a : angka) {
            if (a % 2 == 0) {
                jumlahGenap++;
            }
        }

        System.out.println("== Latihan 3: Hitung Angka Genap ==");
        System.out.println("Jumlah angka genap: " + jumlahGenap);
    }
}
