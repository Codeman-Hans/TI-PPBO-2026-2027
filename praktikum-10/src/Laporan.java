public class Laporan implements  Cetak {
    private String judul;
    private int jumlahHalaman;

    public Laporan(String judul, int jumlahHalaman) {
        this.judul = judul;
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void cetak() {
        System.out.println("[LAPORAN] " + judul + " (" + jumlahHalaman + " halaman)");
    }
}
