import java.util.Scanner;

public class RekapLaundry21 {

    public static Scanner sc = new Scanner(System.in);

    // input nama layanan dan harga per kg
    public static void inputLayanan(String[] layanan, int[] harga) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + " : ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg        : ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }
    }

    // input berat cucian
    public static void inputData(int[][] data, String[] layanan) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    // tampilkan tabel
    public static void tampilData(int[][] data, String[] layanan, int[] harga) {
        // baris judul
        System.out.print("Layanan\t\tHarga/kg\t");
        for (int j = 0; j < data[0].length; j++) {
            System.out.print("Hari ke-" + (j + 1) + "\t");
        }
        System.out.println();

        // baris data
        for (int i = 0; i < data.length; i++) {
            System.out.print(layanan[i] + "\t" + harga[i] + "\t\t");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + "\t\t");
            }
            System.out.println();
        }
    }

    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    public static void layananTerbanyak(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan berat tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    public static int hariTersibuk(int[][] data) {
        int idxHari = 0;
        int totalMax = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalMax) {
                totalMax = totalHari;
                idxHari = j;
            }
        }
        return idxHari;
    }

    public static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println("Pendapatan " + layanan[i] + " : Rp" + pendapatan);
            totalSemua += pendapatan;
        }
        System.out.println("Total pendapatan " + data[0].length + " hari : Rp" + totalSemua);
    }

    public static void main(String[] args) {
        System.out.print("Jumlah layanan : ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Jumlah hari    : ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        int[][] data = new int[jmlLayanan][jmlHari];

        inputLayanan(layanan, harga);
        inputData(data, layanan);

        System.out.println("\n=== Data Cucian (kg) ===");
        tampilData(data, layanan, harga);

        System.out.println("\n=== Total Per Layanan ===");
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.println(layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        layananTerbanyak(data, layanan);

        int idx = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idx + 1));

        System.out.println("\n=== Pendapatan ===");
        hitungPendapatan(data, layanan, harga);

    }
}
