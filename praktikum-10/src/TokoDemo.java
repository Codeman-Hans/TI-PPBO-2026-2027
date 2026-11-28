import java.util.Scanner;

public class TokoDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("======= SISTEM PEMBAYARAN TOKO =======");
        System.out.print("Masukkan nominal belanja (Rp): ");
        double jumlah = sc.nextDouble();

        if (jumlah <= 0) {
            System.out.println("Nominal belanja harus lebih dari 0.");
            return;
        }

        MetodePembayaran[] daftarMetode = {
            new Tunai("Tunai"),
            new KartuKredit("Kartu Kredit Visa"),
            new KartuKredit("Kartu Kredit Mastercard"),
            new EWallet("Gopay"),
            new EWallet("Ovo"),
        };

        MetodePembayaran termurah = null;
        double totalBersihTermurah = 0;

        System.out.println();
        for (MetodePembayaran m : daftarMetode) {
            System.out.println("----------------------------------------");
            m.prosesPembayaran(jumlah);

            double cashback = 0;
            if (m instanceof BisaCashback) {
                cashback = ((BisaCashback) m).hitungCashback(jumlah);
                System.out.println("Cashback       : " + MetodePembayaran.rupiah(cashback));
            }

            // Total bersih = jumlah + biaya admin - cashback
            double totalBersih = jumlah + m.hitungBiayaAdmin(jumlah) - cashback;
            System.out.println("Total Bersih   : " + MetodePembayaran.rupiah(totalBersih));

            if (termurah == null || totalBersih < totalBersihTermurah) {
                termurah = m;
                totalBersihTermurah = totalBersih;
            }
        }

        System.out.println("========================================");
        System.out.println("Metode paling hemat : " + termurah.getNamaMetode());
        System.out.println("Total bersih        : " + MetodePembayaran.rupiah(totalBersihTermurah));
        System.out.println("========================================");
    }
}
