import java.util.Scanner;

public class BankSampah21 {

    public static Scanner sc = new Scanner(System.in);

    // a. Fungsi input setoran
    public static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah " + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    // b. Fungsi menampilkan setoran
    public static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== Data Setoran ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah " + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    // c. Fungsi menghitung total setoran
    public static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }

    // d. Fungsi menghitung saldo
    public static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    // e. Fungsi mencari nasabah dengan setoran terbanyak
    public static int nasabahTerbanyak(double[] setoran) {
        int indeksMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksMax]) {
                indeksMax = i;
            }
        }
        return indeksMax;
    }

    // f. Fungsi main
    public static void main(String[] args) {
        double hargaPerKg = 3000;

        System.out.print("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n);

        tampilSetoran(setoran);

        System.out.println("\n=== Saldo Setiap Nasabah ===");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], hargaPerKg);
            System.out.println("Nasabah " + (i + 1) + ": Rp" + saldo);
        }

        double total = totalSetoran(setoran);
        System.out.println("\nTotal setoran seluruh nasabah: " + total + " kg");

        int terbanyak = nasabahTerbanyak(setoran);
        System.out.println("Nasabah dengan setoran terbanyak: Nasabah " + (terbanyak + 1) + " (" + setoran[terbanyak] + " kg)");
    }
}
