public class Struk implements Cetak {
    private String toko;
    private double total;

    public Struk(String toko, double total) {
        this.toko = toko;
        this.total = total;
    }

    @Override
    public void cetak() {
        String nominal = String.format("%,.0f", total);
        System.out.println("[STRUK]  " + toko + " - Total: Rp " + nominal);
    }
 }
