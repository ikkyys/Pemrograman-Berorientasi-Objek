
import java.util.Scanner;

class Buku {

    private String judul;
    private String penulis;
    private int tahunTerbit;

    // Constructor
    public Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    // Method menampilkan informasi
    public void tampilkanInfo() {
        System.out.println("\n=== DATA BUKU ===");
        System.out.println("Judul        : " + judul);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
    }
}

public class MainBuku {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input buku pertama
        System.out.println("=== INPUT BUKU PERTAMA ===");

        System.out.print("Judul: ");
        String judul1 = input.nextLine();

        System.out.print("Penulis: ");
        String penulis1 = input.nextLine();

        System.out.print("Tahun Terbit: ");
        int tahun1 = input.nextInt();
        input.nextLine();

        // Input buku kedua
        System.out.println("\n=== INPUT BUKU KEDUA ===");

        System.out.print("Judul: ");
        String judul2 = input.nextLine();

        System.out.print("Penulis: ");
        String penulis2 = input.nextLine();

        System.out.print("Tahun Terbit: ");
        int tahun2 = input.nextInt();

        // Membuat dua objek
        Buku buku1 = new Buku(judul1, penulis1, tahun1);
        Buku buku2 = new Buku(judul2, penulis2, tahun2);

        // Menampilkan informasi
        buku1.tampilkanInfo();
        buku2.tampilkanInfo();

        input.close();
    }
}
