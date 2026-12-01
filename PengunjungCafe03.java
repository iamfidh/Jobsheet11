public class PengunjungCafe03 {
    static void daftarPengunjung( int nomorMeja, String... namaPengunjung){
        System.out.println("Meja nomor: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println(nama);
        }
    }
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for(int nilai : harga) {
            total += nilai;
        }
        return total;
    }
    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(1, tamu);

        int total1 = hitungTotalBelanja(15000);
        System.out.println("Total 1 barang: Rp" + total1);
        int total3 = hitungTotalBelanja(15000, 20000, 12000);
        System.out.println("Total 3 barang: Rp" + total3);
        int total5 = hitungTotalBelanja(15000, 20000, 12000, 8000, 25000);
        System.out.println("Total 5 barang: Rp" + total5);
    }
}
