public class EWallet extends MetodePembayaran implements BisaCashback {
    private static final double CASHBACK_MAKSIMAL = 20000;

    public EWallet(String namaMetode) {
        super(namaMetode);
    }

    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return 1000;  // Biaya admin tetap
    }

    @Override
    public double hitungCashback(double jumlah) {
        double cashback = jumlah * 0.05;  // Cashback 5%
        if (cashback > CASHBACK_MAKSIMAL) {
            cashback = CASHBACK_MAKSIMAL; // Dibatasi maksimal 20000
        }
        return cashback;
    }
}
