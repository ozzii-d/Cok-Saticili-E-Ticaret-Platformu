package eticaret.model;

import java.time.LocalDate;
import java.util.*;

public class Product {
    private final String name, imagePath, features;
    private final double price;
    private final int shipDays;
    private final Seller seller;
    private final List<Review> reviews = new ArrayList<>();

    public Product(String name, double price, String imagePath, String features, int shipDays, Seller seller) {
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;
        this.features = features;
        this.shipDays = shipDays;
        this.seller = seller;
    }

    public Product addReview(String author, int stars, String text) {
        reviews.add(new Review(author, stars, text));
        return this;
    }

    public LocalDate shipDate() { return LocalDate.now().plusDays(shipDays); }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getImagePath() { return imagePath; }
    public String getFeatures() { return features; }
    public Seller getSeller() { return seller; }
    public List<Review> getReviews() { return Collections.unmodifiableList(reviews); }
}
