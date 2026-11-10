public class Latihan4 {
    static String rupiah(double nilai) {
        return "Rp " + String.format("%,.0f", nilai);
    }

    public static void main(String[] args) {
        Manager mgr = new Manager("Budi", "M001", 3000000, 1000000);
        Direktur dir = new Direktur("Rina", "D001", 5000000, 1500000, 2000000);

        System.out.println("Manager : " + mgr.nama);
        System.out.println(" Gaji Pokok        : " + rupiah(mgr.gajiPokok));
        System.out.println(" Tunjangan Jabatan : " + rupiah(mgr.getTunjanganJabatan()));
        System.out.println(" Gaji Total        : " + rupiah(mgr.hitungGaji()));

        System.out.println();

        System.out.println("Direktur : " + dir.nama);
        System.out.println(" Gaji Pokok        : " + rupiah(dir.gajiPokok));
        System.out.println(" Tunjangan Jabatan : " + rupiah(dir.getTunjanganJabatan()));
        System.out.println(" Tunjangan Saham   : " + rupiah(dir.getTunjanganSaham()));
        System.out.println(" Gaji Total        : " + rupiah(dir.hitungGaji()));
    }
}
