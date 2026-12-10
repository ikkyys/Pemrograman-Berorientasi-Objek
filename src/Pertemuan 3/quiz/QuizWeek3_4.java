import java.util.Scanner;

public class QuizWeek3_4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int kodeHari;

        System.out.print("Masukkan kode hari (0-6): ");
        kodeHari = input.nextInt();

        if (kodeHari == 0) {
            System.out.println("Minggu");
        } else if (kodeHari == 1) {
            System.out.println("Senin");
        } else if (kodeHari == 2) {
            System.out.println("Selasa");
        } else if (kodeHari == 3) {
            System.out.println("Rabu");
        } else if (kodeHari == 4) {
            System.out.println("Kamis");
        } else if (kodeHari == 5) {
            System.out.println("Jumat");
        } else if (kodeHari == 6) {
            System.out.println("Sabtu");
        } else {
            System.out.println("Kode hari tidak valid.");
        }

        input.close();
    }
}
