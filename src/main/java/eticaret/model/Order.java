package eticaret.model;

import java.time.LocalDate;
import java.util.*;

public class Order {
    public record Line(String name, int quantity, String store, LocalDate shipDate) {}

    private static int nextNo = 1001;
    private final int no = nextNo++;
    private final LocalDate date = LocalDate.now();
    private final List<Line> lines;
    private final double total;
    private final Installment installment;

    Order(Map<Product, Integer> cart, double total, Installment installment) {
        this.lines = cart.entrySet().stream()
                .map(e -> new Line(e.getKey().getName(), e.getValue(),
                        e.getKey().getSeller().getStoreName(), e.getKey().shipDate()))
                .toList();
        this.total = total;
        this.installment = installment;
    }

    public int getNo() { return no; }
    public LocalDate getDate() { return date; }
    public List<Line> getLines() { return lines; }
    public double getTotal() { return total; }
    public Installment getInstallment() { return installment; }
}
