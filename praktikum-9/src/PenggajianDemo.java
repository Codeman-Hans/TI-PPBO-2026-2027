public class PenggajianDemo {
    static String rupiah(double nilai) {
        return "Rp " + String.format("%,.0f", nilai);
    }

    public static void main(String[] args) {
        Pegawai[] daftarPegawai = {
                new Manager("Budi", "M001", 3000000, 1000000),
                new Staff("Siti", "S001", 2000000, 500000),
                new Staff("Andi", "S001", 2000000, 300000),
                new Direktur("Rina", "D001", 5000000, 1500000, 2000000),
        };

        System.out.println("====== DAFTAR GAJI PEGAWAI ======");
        double totalGaji = 0;
        for (Pegawai pg : daftarPegawai) {
            double gaji = pg.hitungGaji(); // versi sesuai jenis
            String jenis = pg.getClass().getSimpleName();
            System.out.printf("%-8s %-10s : %s%n", pg.nama, "(" + jenis + ")", rupiah(gaji));
            totalGaji += gaji;
        }

        System.out.println("-------------------------------------");
        System.out.println("Total Gaji Perusahaan : " + rupiah(totalGaji));
    }
}
