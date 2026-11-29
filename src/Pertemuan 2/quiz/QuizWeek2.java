
import java.util.Scanner;

public class QuizWeek2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double r, t, volume;

        System.out.print("Masukkan jari-jari tabung: ");
        r = input.nextDouble();

        System.out.print("Masukkan tinggi tabung: ");
        t = input.nextDouble();

        volume = Math.PI * Math.pow(r, 2) * t;

        System.out.println("Volume tabung = " + volume);

        input.close();
    }
}
