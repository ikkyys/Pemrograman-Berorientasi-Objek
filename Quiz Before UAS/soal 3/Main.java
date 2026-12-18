import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Pengiriman[] layanan = {
            new Reguler(),
            new Express(),
            new ExpressPremium()
        };

        int pilihan;
        int berat;

        do {
            System.out.println("\n=== JASA PENGIRIMAN ===");
            System.out.println("1. Reguler");
            System.out.println("2. Express");
            System.out.println("3. Express Premium");
            System.out.println("0. Keluar");
            System.out.print("Pilih layanan: ");

            try {
                pilihan = input.nextInt();

                if (pilihan == 0) {
                    break;
                }

                System.out.print("Berat barang: ");
                berat = input.nextInt();

                int biaya = layanan[pilihan - 1].hitungBiaya(berat);

                System.out.println("Biaya pengiriman: Rp" + biaya);

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka.");

            } catch (Exception e) {
                System.out.println("Transaksi gagal.");

            } finally {
                System.out.println("Proses selesai.");
            }

        } while (true);

        System.out.println("Program selesai.");

        input.close();
    }
}