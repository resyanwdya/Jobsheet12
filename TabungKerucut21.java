import java.util.Scanner;

public class TabungKerucut21 {

    // Luas lingkaran = phi x r x r
    public static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    // Volume tabung = luas alas x tinggi (memanggil luasLingkaran)
    public static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    // Luas permukaan tabung = 2 x phi x r x (r + t)
    public static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }

    // Volume kerucut = volume tabung / 3 (memanggil volumeTabung)
    public static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU TABUNG & KERUCUT ===");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            if (pilihan == 1) {
                System.out.print("Masukkan jari-jari: ");
                double r = sc.nextDouble();
                System.out.printf("Luas lingkaran = %.2f\n", luasLingkaran(r));

            } else if (pilihan == 2) {
                System.out.print("Masukkan jari-jari: ");
                double r = sc.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double t = sc.nextDouble();
                System.out.printf("Volume tabung = %.2f\n", volumeTabung(r, t));

            } else if (pilihan == 3) {
                System.out.print("Masukkan jari-jari: ");
                double r = sc.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double t = sc.nextDouble();
                System.out.printf("Luas permukaan tabung = %.2f\n", luasPermukaanTabung(r, t));

            } else if (pilihan == 4) {
                System.out.print("Masukkan jari-jari: ");
                double r = sc.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double t = sc.nextDouble();
                System.out.printf("Volume kerucut = %.2f\n", volumeKerucut(r, t));

            } else if (pilihan == 0) {
                System.out.println("Program selesai. Terima kasih!");

            } else {
                System.out.println("Pilihan tidak valid, coba lagi.");
            }

        } while (pilihan != 0);

        sc.close();
    }
}
