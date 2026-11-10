public class Persegi extends BangunDatar {
    private double sisi;

    // Contructor untuk Latihan 2 dan 3
    public Persegi(double sisi) {
        this("Persegi", sisi);
    }

    // Constructor untuk Tugas
    public Persegi(String namaBangun, double sisi) {
        super(namaBangun);
        this.sisi = sisi;
    }

    public double getSisi() {
        return sisi;
    }

    @Override
    public double hitungLuas() {
        return sisi * sisi;
    }

    @Override
    public double hitungKeliling() {
        return 4 * sisi;
    }
}
