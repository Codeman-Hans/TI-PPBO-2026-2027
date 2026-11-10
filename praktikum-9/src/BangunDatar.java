public class BangunDatar {
    protected String namaBangun;

    // Constructor tanpa parameter: tetap dipakai oleh Latihan 2 dan 3
    public BangunDatar() {
        this("Bangun Datar");
    }

    public BangunDatar(String namaBangun) {
        this.namaBangun = namaBangun;
    }

    public String getNamaBangun() {
        return namaBangun;
    }

    public double hitungLuas() {
        return 0; // Nilai default, di-override oleh subclass
    }

    public double hitungKeliling() {
        return 0; // Nilai default, di-override oleh subclass
    }

    // format angka dua desimal (koma desimal)
    public static String format(double nilai) {
        return String.format("%,.2f", nilai);
    }

    // TIDAK di-override: hitungLuas() dan hitungKeliling() di dalamnya bersifat polimorfik
    public void tampilkanInfo() {
        System.out.println("Nama     : " + namaBangun);
        System.out.println("Luas     : " + format(hitungLuas()));
        System.out.println("Keliling : " + format(hitungKeliling()));
    }
}
