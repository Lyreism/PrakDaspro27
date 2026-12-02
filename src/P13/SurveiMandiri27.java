package P13;
import java.util.Scanner;

public class SurveiMandiri27 {
    public static void main(String[] args) {
        Scanner ryuh = new Scanner(System.in);
        int[][] survei = new int[10][6]; 

        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survei[i].length; j++) {
                int jawaban;
                do {
                    System.out.print("Jawaban pertanyaan " + (j + 1) + " (1-5): ");
                    jawaban = ryuh.nextInt();
                    if (jawaban < 1 || jawaban > 5) {
                        System.out.println("Jawaban harus bernilai 1 sampai 5.");
                    }
                } while (jawaban < 1 || jawaban > 5);
                survei[i][j] = jawaban;
            }
        }

        double totalSemua = 0;
        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap responden:");
        for (int i = 0; i < survei.length; i++) {
            int totalResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
            }
            totalSemua += totalResponden;
            System.out.printf("Responden %d: %.2f%n", (i + 1), (double) totalResponden / survei[i].length);
        }

        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap pertanyaan:");
        for (int j = 0; j < survei[0].length; j++) {
            int totalPertanyaan = 0;
            for (int i = 0; i < survei.length; i++) {
                totalPertanyaan += survei[i][j];
            }
            System.out.printf("Pertanyaan %d: %.2f%n", (j + 1), (double) totalPertanyaan / survei.length);
        }

        int jumlahData = survei.length * survei[0].length;
        System.out.println("\n========================================");
        System.out.printf("Rata-rata keseluruhan: %.2f%n", totalSemua / jumlahData);

        ryuh.close();
    }
}