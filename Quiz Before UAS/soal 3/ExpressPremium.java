public class ExpressPremium extends Express {

    public ExpressPremium() {
        super();
        biayaTambahan = 15000;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {

        if (berat < 1 || berat > 50) {
            throw new Exception("Berat tidak valid");
        }

        return biayaTambahan + tarif * berat
    }
}