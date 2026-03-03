public class MataKuliahMain {
    public static void main(String[] args) {

        Matakuliah mk1 = new Matakuliah("112233", "Daspro", 3);

        System.out.println("=== Data Awal Mata Kuliah ===");
        mk1.tampilkanInfo();

        System.out.println("\n=== Setelah Perubahan ===");
        mk1.ubahNamaMK("Basis Data");
        mk1.ubahSKS(4);
        mk1.tampilkanInfo();

        System.out.println("\n=== SKS Tidak Valid ===");
        mk1.ubahSKS(1); 
    }
}
