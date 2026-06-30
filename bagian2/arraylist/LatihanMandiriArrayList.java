package bagian2.arraylist;

import java.util.ArrayList;

public class LatihanMandiriArrayList {
    public static void main(String[] args) {
        latihanDaftarBelanja();
        System.out.println();
        latihanNilaiTerbesar();
        System.out.println();
        latihanNamaAwalA();
    }

    private static void latihanDaftarBelanja() {
        ArrayList<String> daftarBelanja = new ArrayList<>();
        daftarBelanja.add("Beras");
        daftarBelanja.add("Telur");
        daftarBelanja.add("Minyak");
        daftarBelanja.add("Gula");

        System.out.println("== Latihan 1: Daftar Belanja ==");
        System.out.println("Sebelum dihapus: " + daftarBelanja);

        daftarBelanja.remove(1); // hapus item ke-2, indeks dimulai dari 0

        System.out.println("Setelah dihapus: " + daftarBelanja);
        System.out.println("Jumlah akhir  : " + daftarBelanja.size());
    }

    private static void latihanNilaiTerbesar() {
        ArrayList<Integer> angka = new ArrayList<>();
        angka.add(70);
        angka.add(95);
        angka.add(60);
        angka.add(88);
        angka.add(75);

        int terbesar = angka.get(0);
        for (int n : angka) {
            if (n > terbesar) {
                terbesar = n;
            }
        }

        System.out.println("== Latihan 2: Nilai Terbesar ==");
        System.out.println("Data nilai     : " + angka);
        System.out.println("Nilai terbesar : " + terbesar);
    }

    private static void latihanNamaAwalA() {
        ArrayList<String> nama = new ArrayList<>();
        nama.add("Andi");
        nama.add("Budi");
        nama.add("Ayu");
        nama.add("Citra");
        nama.add("Adit");
        nama.add("Doni");

        System.out.println("== Latihan 3: Nama Diawali Huruf A ==");
        for (String n : nama) {
            if (n.startsWith("A")) {
                System.out.println(n);
            }
        }
    }
}
