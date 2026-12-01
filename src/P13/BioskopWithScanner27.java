package P13;
import java.util.Scanner;

public class BioskopWithScanner27 {
    public static void main(String[] args) {
        Scanner ryuh = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = ryuh.nextInt();
            ryuh.nextLine();

            if (menu == 1) {
                while (true) {
                    System.out.print("Masukkan nama: ");
                    nama = ryuh.nextLine();
                    System.out.print("Masukkan baris: ");
                    baris = ryuh.nextInt();
                    System.out.print("Masukkan kolom: ");
                    kolom = ryuh.nextInt();
                    ryuh.nextLine();

                    penonton[baris - 1][kolom - 1] = nama;

                    System.out.print("Input penonton lainnya? (y/n): ");
                    pilihan = ryuh.nextLine();

                    if (pilihan.equalsIgnoreCase("n")) {
                        break;
                    }
                }
            } else if (menu == 2) {
                System.out.println("\nDaftar penonton:");
                for (int i = 0; i < penonton.length; i++) {
                    System.out.printf("%s \t %s\n", penonton[i][0], penonton[i][1]);
                }
            } else if (menu != 3) {
                System.out.println("Menu tidak valid.");
            }
        } while (menu != 3);

        ryuh.close();
    }
}