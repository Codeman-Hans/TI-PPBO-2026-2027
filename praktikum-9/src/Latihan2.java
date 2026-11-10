public class Latihan2 {
    public static void main(String[] args) {
        BangunDatar umum = new BangunDatar();
        Lingkaran l = new Lingkaran(7);
        Persegi p = new Persegi(5);

        System.out.printf("Luas BangunDatar (default) : %.2f%n", umum.hitungLuas());
        System.out.printf("Luas Lingkaran (r = 7)     : %.2f%n", l.hitungLuas());
        System.out.printf("Luas Persegi (sisi = 5)    : %.2f%n", p.hitungLuas());
    }
}
