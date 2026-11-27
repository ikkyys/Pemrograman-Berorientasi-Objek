// Superclass: menyimpan data umum reservasi
public class Reservasi {

    // Encapsulation
    private String nama;
    private String tanggal;
    private int lapangan;

    // Constructor
    public Reservasi() {
        nama = "";
        tanggal = "";
        lapangan = 0;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public void setLapangan(int lapangan) {
        this.lapangan = lapangan;
    }

    // Getter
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
