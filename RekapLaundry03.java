import java.util.Scanner;

public class RekapLaundry03 {
    static Scanner sc = new Scanner(System.in);
    static void inputData(String[] layanan, int[] harga,int[][] data) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nData layanan ke-" + (i + 1));

            System.out.print(" Nama layanan: ");
            layanan[i] = sc.nextLine();

            System.out.print(" Harga per kg: Rp");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nBerat cucian " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(" Hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void tampilData(String[] layanan, int[][] data) {
        System.out.println("\n==== TABEL REKAP LAUNDRY ====");
        System.out.printf("%-25s", "Layanan");

        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-15s", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-25s", layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-15d", data[i][j]);
            }
            System.out.println();
        }
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    static void layananTerbanyak(String[] layanan, int[][] data) {
        int cucianTerbesar = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, cucianTerbesar)) {
                cucianTerbesar = i;
            }
        }
        System.out.println("\nLayanan dengan total cucian tertinggi:");
        System.out.println("Nama layanan : " + layanan[cucianTerbesar]);
        System.out.println("Total berat  : " + totalPerLayanan(data, cucianTerbesar) + " kg");
    }
    static int hariTersibuk(int[][] data) {
        int hariTerbesar = 0;
        int totalTerbesar = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                hariTerbesar = j;
            }
        }
        return hariTerbesar;
    }
    static void tampilPendapatan(String[] layanan, int[][] data, int[] harga) {
        int totalPendapatan = 0;

        System.out.println("\n==== PENDAPATAN LAUNDRY ====");
        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];
            totalPendapatan += pendapatan;
            
            System.out.println(layanan[i] + " : Rp" + pendapatan);
        }
        System.out.println("----------------------------");
        System.out.println("Total Pendapatan : Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputData(layanan, harga, data);
        tampilData(layanan, data);
        layananTerbanyak(layanan, data);

        int hari = hariTersibuk(data);
        System.out.println("\nHari tersibuk: Hari ke-" + (hari + 1));
        tampilPendapatan(layanan, data, harga);

        sc.close();
    }
}
 