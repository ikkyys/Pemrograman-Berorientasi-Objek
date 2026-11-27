
import java.util.Scanner;

class Mahasiswa {

    // Encapsulation
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    // Constructor
    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        nilaiTugas = 0;
        nilaiUTS = 0;
        nilaiUAS = 0;
    }

    // Setter
    public void setNilaiTugas(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            nilaiTugas = nilai;
        } else {
            System.out.println("Nilai Tugas tidak valid!");
        }
    }

    public void setNilaiUTS(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            nilaiUTS = nilai;
        } else {
            System.out.println("Nilai UTS tidak valid!");
        }
    }

    public void setNilaiUAS(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            nilaiUAS = nilai;
        } else {
            System.out.println("Nilai UAS tidak valid!");
        }
    }

    // Getter
    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public double getNilaiUTS() {
        return nilaiUTS;
    }

    public double getNilaiUAS() {
        return nilaiUAS;
    }

    // Menghitung nilai akhir
    public double hitungNilaiAkhir() {
        return (nilaiTugas * 30 / 100) +
               (nilaiUTS * 30 / 100) +
               (nilaiUAS * 40 / 100);
    }

    // Menentukan kelulusan
    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    // Menampilkan data
    public void tampilkanInfo() {
        System.out.println("\n=== DATA MAHASISWA ===");
        System.out.println("NIM         : " + getNim());
        System.out.println("Nama        : " + getNama());
        System.out.println("Nilai Tugas : " + getNilaiTugas());
        System.out.println("Nilai UTS   : " + getNilaiUTS());
        System.out.println("Nilai UAS   : " + getNilaiUAS());
        System.out.println("Nilai Akhir : " + hitungNilaiAkhir());
        System.out.println("Status      : " + tentukanStatus());
    }
}

public class MainMahasiswa {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT DATA MAHASISWA ===");

        System.out.print("NIM: ");
        String nim = input.nextLine();

        System.out.print("Nama: ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        System.out.print("Nilai Tugas: ");
        mhs.setNilaiTugas(input.nextDouble());

        System.out.print("Nilai UTS: ");
        mhs.setNilaiUTS(input.nextDouble());

        System.out.print("Nilai UAS: ");
        mhs.setNilaiUAS(input.nextDouble());

        mhs.tampilkanInfo();

        input.close();
    }
}
