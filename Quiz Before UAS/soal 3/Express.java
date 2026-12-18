public class Express extends Pengiriman {

    public Express() {
        tarif = 20000;
        biayaTambahan = 5000;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        if (berat < 1 || berat > 50) {
            throw new Exception("Berat barang harus 1-50 kg.");
        }

        return (berat * tarif) + biayaTambahan;
    }
}