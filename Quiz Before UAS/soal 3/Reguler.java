public class Reguler extends Pengiriman {

    public Reguler() {
        tarif = 10000;
        biayaTambahan = 0;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        if (berat < 1 || berat > 50) {
            throw new Exception("Berat barang harus 1-50 kg.");
        }

        return (berat * tarif) + biayaTambahan;
    }
}