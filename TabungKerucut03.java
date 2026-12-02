import java.util.Scanner;

public class TabungKerucut03 {
    static double luasLingkaran(double r) {
        double luas = Math.PI * r * r;
        return luas;
    }
    static double volumeTabung(double r, double tinggi) {
        double volume = luasLingkaran(r) * tinggi;
        return volume;
    }
    static double luasPermukaanTabung(double r, double tinggi) {
        double luas = 2 * Math.PI * r * (r + tinggi);
        return luas;
    }
    static double volumeKerucut(double r, double tinggi) {
        double volume = volumeTabung(r, tinggi) / 3;
        return volume;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;
        double r, tinggi;
        do {
            System.out.println("\n=== MENU TABUNG DAN KERUCUT ===");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.println("==============================");
            System.out.println("Pilih menu: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan jari-jari: ");
                    r = sc.nextInt();
                    System.out.println("Luas Lingkaran = " + luasLingkaran(r));
                    break;
                case 2:
                    System.out.print("Masukkan jari-jari: ");
                    r = sc.nextInt();
                    System.out.print("Masukkan tinggi: ");
                    tinggi = sc.nextInt();
                    System.out.println("Volume tabung = " + volumeTabung(r, tinggi));
                    break;
                case 3:
                    System.out.print("Masukkan jari-jari: ");
                    r = sc.nextInt();
                    System.out.print("Masukkan tinggi: ");
                    tinggi = sc.nextInt();
                    System.out.println("Luas permukaan tabung = " + luasPermukaanTabung(r, tinggi));
                    break;
                case 4:
                    System.out.print("Masukkan jari-jari: ");
                    r = sc.nextInt();
                    System.out.print("Masukkan tinggi: ");
                    tinggi = sc.nextInt();
                    System.out.println("Volume kerucut = " + volumeKerucut(r, tinggi));
                    break;
                case 0:
                    System.out.println("Program Selesai");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia");
            }
        } while (pilihan != 0);
        sc.close();
    }
}
