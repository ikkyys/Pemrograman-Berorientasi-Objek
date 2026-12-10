// Subclass yang mewarisi Reservasi dan mengimplementasikan dua interface
public class Booking extends Reservasi implements Pembayaran, PengecekanJadwal {

    private int mulai;
    private int selesai;
    private int biaya;
    private boolean aktif;

    // Constructor
    public Booking() {
        super();
        mulai = 0;
        selesai = 0;
        biaya = 0;
        aktif = false;
    }

    // Setter
    public void setMulai(int mulai) {
        this.mulai = mulai;
    }

    public void setSelesai(int selesai) {
        this.selesai = selesai;
    }

    public void setBiaya(int biaya) {
        this.biaya = biaya;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }

    // Getter
    public int getMulai() {
        return mulai;
    }

    public int getSelesai() {
        return selesai;
    }

    public int getBiaya() {
        return biaya;
    }

    public boolean getAktif() {
        return aktif;
    }

    // FUNCTION DENGAN RETURN VALUE: menerima parameter waktu dan harga,
    // lalu mengembalikan total biaya menggunakan return.
    @Override
    public int hitungBiaya(int mulai, int selesai, int hargaPerJam) {
        int durasi = selesai - mulai;
        int totalBiaya = durasi * hargaPerJam;
        return totalBiaya;
    }

    // FUNCTION DENGAN RETURN VALUE: menerima parameter data jadwal,
    // lalu mengembalikan true jika jadwal bentrok atau false jika tersedia.
    @Override
    public boolean cekBentrok(Booking[] data, int lapangan, String tanggal,
            int mulai, int selesai) {

        for (int i = 0; i < data.length; i++) {
            Booking booking = data[i];

            if (booking.getAktif()
                    && booking.getLapangan() == lapangan
                    && booking.getTanggal().equals(tanggal)
                    && mulai < booking.getSelesai()
                    && selesai > booking.getMulai()) {
                return true;
            }
        }

        return false;
    }
}
