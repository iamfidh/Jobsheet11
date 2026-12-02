import java.util.Scanner;

public class BankSampah03 {
    static Scanner sc = new Scanner(System.in);
    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];

        System.out.println("\n==== INPUT DATA SETORAN ====");
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }
    static void tampilSetoran(double []setoran) {
        System.out.println("\n==== DATA SETORAN NASABAH ====");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " = " + setoran[i] + " kg");
        }
    }
    static double totalSetoran(double []setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }
    static double hitungSaldo(double berat, double harga) {
        double saldo = berat * harga;
        return saldo;
    }
    static int nasabahTerbanyak(double []setoran) {
        int setoranTerbesar = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[setoranTerbesar]) {
                setoranTerbesar = i;
            }
        }
        return setoranTerbesar;
    }
    public static void main(String[] args) {
        System.out.println("===========================");
        System.out.println("    PROGRAM BANK SAMPAH");
        System.out.println("===========================");
        System.out.print("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n);
        double harga = 3000;

        tampilSetoran(setoran);

        double total = totalSetoran(setoran);
        System.out.println("Total seluruh setoran = " + total + " kg");

        System.out.println("\n==== SALDO NASABAH ====");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], harga);
            System.out.println("Nasabah ke-" + (i + 1) + "= Rp" + saldo);
        }
        int index = nasabahTerbanyak(setoran);
        System.out.println("\n==== NASABAH DENGAN SETORAN TERBANYAK ====");
        System.out.println("Nasabah ke-" + (index + 1));
        System.out.println("Berat setoran = " + setoran[index] + " kg");
        sc.close();
    }
}
