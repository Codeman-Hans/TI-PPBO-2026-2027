public class TugasDemo {
    public static void main(String[] args) {
        BangunDatar[] daftarBangun = {
            new Lingkaran("Lingkaran A", 7),
            new Persegi("Persegi A", 5),
            new PersegiPanjang("Persegi Panjang A", 8, 6),
            new Lingkaran("Lingkaran B", 3.5),
            new Persegi("Persegi B", 10),
            new PersegiPanjang("Persegi Panjang B", 12, 9),
        };

        System.out.println("=== DAFTAR BANGUN DATAR ===");
        double totalLuas = 0;
        BangunDatar terbesar = daftarBangun[0];

        for (int i = 0; i < daftarBangun.length; i++) {
            BangunDatar bd = daftarBangun[i];
            System.out.println("Bangun ke-" + (i + 1));
            bd.tampilkanInfo(); // Polimorfik: Hasil sesuai subclass
            System.out.println();

            totalLuas += bd.hitungLuas();
            if (bd.hitungLuas() > terbesar.hitungLuas()) {
                terbesar = bd;
            }
        }

        String garis = "=".repeat(40);
        System.out.println(garis);
        System.out.println("        RINGKASAN HASIL AKHIR");
        System.out.println(garis);
        System.out.println("----- TOTAL LUAS SELURUH BANGUN -----");
        System.out.println("Jumlah Bangun             : " + daftarBangun.length + " Buah");
        System.out.println("Total Luas Seluruh Bangun : " + BangunDatar.format(totalLuas));
        System.out.println("-".repeat(40));
        System.out.println("----- BANGUN DENGAN LUAS TERBESAR -----");
        System.out.println("Nama                      : " + terbesar.getNamaBangun());
        System.out.println("Nilai Luas                : " + BangunDatar.format(terbesar.hitungLuas()));
        System.out.println("Nilai Keliling            : " + BangunDatar.format(terbesar.hitungKeliling()));
        System.out.println(garis);
    }
}
