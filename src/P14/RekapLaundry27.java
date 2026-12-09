package P14;

import java.util.Scanner;

public class RekapLaundry27 {

    static String[] buatNamaHari(int jumlahHari) {
        String[] hari = new String[jumlahHari];
        for (int j = 0; j < jumlahHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }
        return hari;
    }

    static String[] inputNamaLayanan(int jumlahLayanan, Scanner ryuh) {
        String[] layanan = new String[jumlahLayanan];
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = ryuh.nextLine();
        }
        return layanan;
    }

    static int[] inputHarga(String[] layanan, Scanner ryuh) {
        int[] harga = new int[layanan.length];
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Harga per kg " + layanan[i] + ": ");
            harga[i] = ryuh.nextInt();
        }
        return harga;
    }

    static int[][] inputData(String[] layanan, String[] hari, Scanner ryuh) {
        int[][] data = new int[layanan.length][hari.length];
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nLayanan: " + layanan[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.print("Berat cucian " + hari[j] + " (kg): ");
                data[i][j] = ryuh.nextInt();
            }
        }
        return data;
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("\n=== REKAP BERAT CUCIAN (kg) ===");
        System.out.printf("%-15s %-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-11s", h);
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s %-10d", layanan[i], harga[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-11d", data[i][j]);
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

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total cucian tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > totalMax) {
                totalMax = totalHari;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== PENDAPATAN ===");
        int totalPendapatan = 0;
        for (int i = 0; i < layanan.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            totalPendapatan += pendapatan;
            System.out.println(layanan[i] + ": Rp" + pendapatan);
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner ryuh = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = ryuh.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = ryuh.nextInt();
        ryuh.nextLine(); 

        String[] layanan = inputNamaLayanan(jumlahLayanan, ryuh);
        int[] harga = inputHarga(layanan, ryuh);
        String[] hari = buatNamaHari(jumlahHari);

        int[][] data = inputData(layanan, hari, ryuh);

        tampilTabel(data, layanan, harga, hari);

        System.out.println("\n=== TOTAL PER LAYANAN ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        tampilLayananTertinggi(data, layanan);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]);

        tampilPendapatan(data, layanan, harga);

        ryuh.close();
    }
}