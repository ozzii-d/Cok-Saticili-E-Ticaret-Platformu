package eticaret.model;

public class Seller extends Account {
    private final String storeName;
    private final double rating;

    public Seller(String id, String name, String email, String password, String storeName, double rating) {
        super(id, name, email, password);
        this.storeName = storeName;
        this.rating = rating;
    }

    public String getStoreName() { return storeName; }
    public double getRating() { return rating; }
}
