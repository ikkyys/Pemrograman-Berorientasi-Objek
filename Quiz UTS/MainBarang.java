
import java.util.Scanner;

class Barang {

    private String kodeBarang;
    private String namaBarang;
    private int harga;
    private int stok;


    public Barang(String kodeBarang, String namaBarang,
                  int harga, int stok) {

        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;

        if (harga > 0 && stok >= 0) {
            this.harga = harga;
            this.stok = stok;
        } else {
            this.harga = 0;
            this.stok = 0;
            System.out.println("Data barang tidak valid!");
        }
    }
