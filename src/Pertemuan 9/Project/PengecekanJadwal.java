// Interface kedua untuk pengecekan jadwal booking
public interface PengecekanJadwal {

    boolean cekBentrok(Booking[] data, int lapangan, String tanggal,
            int mulai, int selesai);
}
