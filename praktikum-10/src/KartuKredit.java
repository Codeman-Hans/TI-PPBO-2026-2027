public class KartuKredit extends MetodePembayaran implements BisaCashback {
    public KartuKredit(String namaMetode) {
        super(namaMetode);
    }

    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return jumlah * 0.02; // Biaya admin 2%
    }

    @Override
    public double hitungCashback(double jumlah) {
        return jumlah * 0.01; // Cashback 1%
    }
}
