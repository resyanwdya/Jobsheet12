import java.util.Scanner;

public class RekapLaundry21 {

    public static Scanner sc = new Scanner(System.in);

    // fungsi untuk input berat cucian tiap layanan tiap hari
    public static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat hari " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    // fungsi untuk menampilkan data dalam bentuk tabel
    public static void tampilData(int[][] data, String[] layanan, String[] hari, int[] harga) {
        // baris judul
        System.out.print("Layanan\t\tHarga/kg\t");
        for (int j = 0; j < hari.length; j++) {
            System.out.print(hari[j] + "\t");
        }
        System.out.println();

        // baris data
        for (int i = 0; i < data.length; i++) {
            System.out.print(layanan[i] + "\t" + harga[i] + "\t\t");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // total berat cucian satu layanan selama 6 hari
    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    // menampilkan layanan dengan total berat tertinggi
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

    // mengembalikan indeks hari dengan total berat terbesar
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

    // menghitung dan menampilkan pendapatan tiap layanan dan totalnya
    public static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println("Pendapatan " + layanan[i] + " : Rp" + pendapatan);
            totalSemua += pendapatan;
        }
        System.out.println("Total pendapatan 6 hari : Rp" + totalSemua);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[4][6];

        inputData(data, layanan, hari);

        System.out.println("\n=== Data Cucian (kg) ===");
        tampilData(data, layanan, hari, harga);

        System.out.println("\n=== Total Per Layanan ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        layananTerbanyak(data, layanan);

        int idx = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idx]);

        System.out.println("\n=== Pendapatan ===");
        hitungPendapatan(data, layanan, harga);

    }
}
