// Nama: Hasan
// NPM : 2210010417
package tugas;

public class MainTugas {
    public static void main(String[] args) {
        String[] mataKuliah = {
            "Pemrograman Berbasis Objek 1",
            "Struktur Data",
            "Basis Data"
        };

        System.out.println("== Daftar Mata Kuliah ==");
        for (String mk : mataKuliah) {
            System.out.println("- " + mk);
        }
        System.out.println();

        KelasKuliah kelas = new KelasKuliah();
        kelas.tambahMahasiswa(new Mahasiswa("Hasan", "2210010417", 85));
        kelas.tambahMahasiswa(new Mahasiswa("Andi", "2210010401", 78));
        kelas.tambahMahasiswa(new Mahasiswa("Budi", "2210010402", 55));
        kelas.tambahMahasiswa(new Mahasiswa("Citra", "2210010403", 90));
        kelas.tambahMahasiswa(new Mahasiswa("Dewi", "2210010404", 62));

        kelas.tampilkanSemua();
        System.out.println();
        System.out.println("Rata-rata nilai      : " + kelas.hitungRataRata());
        System.out.println("Jumlah mahasiswa lulus: " + kelas.jumlahLulus());
        System.out.println("Jumlah data awal      : " + kelas.jumlahData());
        System.out.println();

        System.out.println("== Menambahkan Mahasiswa Baru ==");
        kelas.tambahMahasiswa(new Mahasiswa("Eko", "2210010405", 70));
        kelas.tampilkanSemua();
        System.out.println();
        System.out.println("Jumlah data terbaru   : " + kelas.jumlahData());
        System.out.println("Rata-rata terbaru     : " + kelas.hitungRataRata());
        System.out.println("Jumlah lulus terbaru  : " + kelas.jumlahLulus());
    }
}
