public class Mahasiswa {
    String nim;
    String nama;
    int tahunMasuk;
    Matakuliah[] MatakuliahDiambil;
    int jumlahMK;

    public Mahasiswa(String nim, String nama, int tahunMasuk, int kapasitasMK) {
        this.nim = nim;
        this.nama = nama;
        this.tahunMasuk = tahunMasuk;
        this.MatakuliahDiambil = new Matakuliah[kapasitasMK];
        this.jumlahMK = 0;
    }
    public void tambahMataKuliah(Matakuliah mataKuliah) {
        if (jumlahMK < MatakuliahDiambil.length) {
            MatakuliahDiambil[jumlahMK] = mataKuliah;
            jumlahMK++;
        } else {
            System.out.println("Matkul penuh!");
        }
    }
    public int hitungTotalSKS() {
        int total = 0;
        for (int i = 0; i < jumlahMK; i++) {
            total += MatakuliahDiambil[i].sks;
        }
        return total;
    }
    public void tampilkanInfo() {
        System.out.println("NIM           : " + nim);
        System.out.println("Nama          : " + nama);
        System.out.println("Tahun Masuk   : " + tahunMasuk);
        System.out.println("Daftar Matkul:");

        for (int i = 0; i < jumlahMK; i++) {
            MatakuliahDiambil[i].tampilkanInfo();
            System.out.println("-------------------");
        }
        System.out.println("Total SKS     : " + hitungTotalSKS());
    }
}
