public abstract class MetodePembayaran {
    protected String namaMetode;

    public MetodePembayaran(String namaMetode) {
        this.namaMetode = namaMetode;
    }

    public String getNamaMetode() {
        return namaMetode;
    }

    // Abstract method: cara hitung biaya admin berbeda di tiap metode
    public abstract double hitungBiayaAdmin(double jumlah);

    // Method biasa: diwarisi apa adanya oleh semua subclass
    public void prosesPembayaran(double jumlah) {
        double biayaAdmin = hitungBiayaAdmin(jumlah); // Polimorfik
        double totalBayar = jumlah + biayaAdmin;

        System.out.println("Metode         : " + namaMetode);
        System.out.println("Jumlah Belanja : " + rupiah(jumlah));
        System.out.println("Biaya Admin    : " + rupiah(biayaAdmin));
        System.out.println("Total Dibayar  : " + rupiah(totalBayar));
    }

    // Format angka menjadi rupiah
    public static String rupiah(double nilai) {
        return "Rp " + String.format("%,.0f",nilai);
    }
}
