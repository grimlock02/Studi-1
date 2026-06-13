public class Main {

    public static void main(String[] args) {

        // Membuat 5 objek mahasiswa
        Mahasiswa mhs1 = new Mahasiswa(
                "Andi Pratama",
                "2440001",
                "Teknik Informatika",
                3.75);

        Mahasiswa mhs2 = new Mahasiswa(
                "Budi Santoso",
                "2440002",
                "Sistem Informasi",
                3.40);

        Mahasiswa mhs3 = new Mahasiswa(
                "Citra Lestari",
                "2440003",
                "Teknik Informatika",
                3.90);

        Mahasiswa mhs4 = new Mahasiswa(
                "Joni Suhartono",
                "2440004",
                "Teknik Industri",
                3.00);

        Mahasiswa mhs5 = new Mahasiswa(
                "Bulan Suci",
                "2440005",
                "Akuntansi",
                3.20);

        System.out.println("=== DATA MAHASISWA ===\n");

        // Menampilkan seluruh data mahasiswa
        mhs1.tampilkanInfo();
        mhs2.tampilkanInfo();
        mhs3.tampilkanInfo();
        mhs4.tampilkanInfo();
        mhs5.tampilkanInfo();
    }
}