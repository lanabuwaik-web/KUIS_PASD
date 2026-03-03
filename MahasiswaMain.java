public class MahasiswaMain {
    public static void main(String[] args) {

        Matakuliah mk1 = new Matakuliah("MK001", "Pemrograman Dasar", 3);
        Matakuliah mk2 = new Matakuliah("MK002", "Struktur Data", 3);
        Matakuliah mk3 = new Matakuliah("MK003", "Basis Data", 2);

        Mahasiswa mhs1 = new Mahasiswa("23001", "Ahmad", 2023, 5);

        mhs1.tambahMataKuliah(mk1);
        mhs1.tambahMataKuliah(mk2);
        mhs1.tambahMataKuliah(mk3);

        System.out.println("=== Data Mahasiswa ===");
        mhs1.tampilkanInfo();
    }
}
