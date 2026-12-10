import java.util.Scanner;

public class QuizWeek3_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double pembelian, diskon, totalBayar;

        System.out.print("Masukkan jumlah pembelian: Rp");
        pembelian = input.nextDouble();

        if (pembelian >= 100000) {
            diskon = pembelian * 0.10;
        } else {
            diskon = 0;
        }

        totalBayar = pembelian - diskon;

        System.out.println("Jumlah pembelian : Rp" + pembelian);
        System.out.println("Diskon           : Rp" + diskon);
        System.out.println("Total bayar      : Rp" + totalBayar);

        input.close();
    }
}
