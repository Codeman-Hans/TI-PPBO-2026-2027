public class Latihan1 {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN 1: BangunDatar Abstract ===");

        BangunDatar[] daftar = {
                new Persegi(5),
                new PersegiPanjang(6,4),
                new Lingkaran(7),
        };

        for (BangunDatar b : daftar) {
            System.out.println("Bangun    : " + b.namaBangun);
            System.out.printf("Luas      : %.2f%n", b.hitungLuas());
            System.out.printf("Keliling  : %.2f%n", b.hitungKeliling());
            System.out.println("--------------------------");
        }
    }
}
