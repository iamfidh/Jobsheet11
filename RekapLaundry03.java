public class RekapLaundry03 {
    static String[] layanan = {
        "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"
    };
    static int[] harga = {6000, 8000, 5000, 12000};
    static void inputData(int[][] data) {
        int[][] dataCucian = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = dataCucian[i][j];
            }
        }
    }
    static void tampilData(String[] layanan, int[][] data) {
        System.out.println("\n==== TABEL REKAP LAUNDRY ====");
        System.out.print("Layanan\t\t");
        
        for (int j = 0; j < data[0].length; j++) {
            System.out.print("Hari " + (j + 1) + "\t");
        }
        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.print(layanan[i] + "\t");

            if (layanan[i].length() < 8) {
                System.out.print("\t");
            }
            for (int berat : data[i]) {
                System.out.print(berat + "\t");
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
    static void layananTerbanyak(int[][] data) {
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
        int[][] data = new int[4][6];
        inputData(data);
        tampilData(layanan, data);
        layananTerbanyak(data);

        int hari = hariTersibuk(data);
        System.out.println("\nHari tersibuk: Hari " + (hari + 1));
        tampilPendapatan(layanan, data, harga);
    }
}
