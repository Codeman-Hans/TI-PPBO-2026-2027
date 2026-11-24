public class RentalDemo {
    static String rupiah(double nilai) {
        return "Rp " + String.format("%,.0f", nilai);
    }

    public static void main(String[] args) {
        Kendaraan[] daftar = {
                new Mobil("Avanza"),
                new Motor("Trail KLX"),
                new Mobil("Xenia"),
                new Sepeda("Polygon"),
                new Jeep("Rubicon"),
        };

        int hari = 5;
        double total = 0;

        System.out.println("=== RENTAL KENDARAAN (" + hari + " hari) ===");
        for (Kendaraan k : daftar) {
            double biaya = k.hitungBiayaSewa(hari);
            System.out.printf("%-10s : %s%n", k.merek, rupiah(biaya));
            total += biaya;

            if (k instanceof BisaOffroad) {
                ((BisaOffroad) k).jelajahOffroad();
            }
        }

        System.out.println("----------------------------");
        System.out.println("Total sewa " + hari + " hari: " + rupiah(total));
    }
}
