public class Latihan4 {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN 4: Interface Cetak ===");

        Cetak[] daftarCetak = {
             new Laporan("Laporan Praktikum 10",20),
             new Struk(" Toko Maju Jaya",150000),
             new Laporan("Laporan praktikum 9",35),
             new Struk(" Toko Sumber Rezeki",87500),
        };

        for (Cetak c : daftarCetak) {
            c.cetak(); // satu perulangan 2 class yang tidak berhubungan
        }
    }
}
