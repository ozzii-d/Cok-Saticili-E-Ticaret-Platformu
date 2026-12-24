package eticaret.model;

/** Taksit seçenekleri (vade farkı oranları örnektir). */
public enum Installment {
    TEK("Tek çekim", 1, 0), UC("3 taksit", 3, 0), ALTI("6 taksit", 6, 0.05), DOKUZ("9 taksit", 9, 0.09);

    private final String label;
    private final int count;
    private final double rate;

    Installment(String label, int count, double rate) {
        this.label = label;
        this.count = count;
        this.rate = rate;
    }

    public int getCount() { return count; }
    public double total(double price) { return price * (1 + rate); }
    public double monthly(double price) { return total(price) / count; }
    @Override public String toString() { return label; }
}
