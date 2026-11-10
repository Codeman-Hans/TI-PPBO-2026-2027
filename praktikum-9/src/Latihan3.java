public class Latihan3 {
    public static void main(String[] args) {
        BangunDatar[] daftarBangun = {
                new Lingkaran(7),
                new Persegi(5),
                new Lingkaran(3.5),
                new Persegi(10)
        };

        double totalLuas = 0;
        int nomor = 1;
        for (BangunDatar bd : daftarBangun) {
            double luas = bd.hitungLuas();
            String jenis = (bd instanceof Lingkaran) ? "Lingkaran" : "Persegi";
            System.out.printf("%d. %-10s : %8.2f%n", nomor, jenis, luas);
            totalLuas += luas;
            nomor++;
        }

        System.out.println("-------------------------");
        System.out.printf("   Total Luas : %8.2f%n", totalLuas);
    }
}
