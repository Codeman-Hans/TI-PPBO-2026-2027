public class Lingkaran extends BangunDatar {
    private double radius;

    // Constructor untuk Latihan 2 dan 3
    public Lingkaran(double radius) {
        this("Lingkaran", radius);
    }

    // Constructor untuk Tugas
    public Lingkaran(String namaBangun, double radius) {
        super((namaBangun));
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double hitungLuas() {
        return Math.PI * radius * radius;
    }

    @Override
    public double hitungKeliling() {
        return  2 * Math.PI * radius;
    }
}
