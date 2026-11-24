public class Latihan3 {
    public static void main(String[] args) {
        System.out.println("=== LATIHAN 3: pinguin pada Array Hewan ===");

        Hewan[] daftar = {
                new Kucing("Milo"),
                new Bebek("Donal"),
                new Elang("Garuda"),
                new Pinguin("Pingu"),
        };

        for (Hewan h : daftar) {
            h.bersuara();

            if (h instanceof BisaTerbang) {
                ((BisaTerbang) h).terbang();
            }
            if (h instanceof BisaBerenang) {
                ((BisaBerenang) h).berenang();
            }
            System.out.println("---");
        }
    }
}
