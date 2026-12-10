// Superclass untuk menyimpan data umum reservasi
public class Reservasi {

    // Atribut dibuat private agar tidak dapat diakses langsung dari luar class
    private String nama;
    private String tanggal;
    private int lapangan;

    // Constructor untuk memberi nilai awal
    public Reservasi() {
        nama = "";
        tanggal = "";
        lapangan = 0;
    }

    // Setter untuk mengubah nilai atribut private
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public void setLapangan(int lapangan) {
        this.lapangan = lapangan;
    }

    // Getter untuk mengambil nilai atribut private
    public String getNama() {
        return nama;
    }

    public String getTanggal() {
        return tanggal;
    }

    public int getLapangan() {
        return lapangan;
    }
}
