package eticaret.model;

import java.util.*;

public class Customer extends Account {
    private final String address;
    private final Map<Product, Integer> cart = new LinkedHashMap<>();
    private final Set<Product> favorites = new LinkedHashSet<>();
    private final List<Order> orders = new ArrayList<>();

    public Customer(String id, String name, String email, String password, String address) {
        super(id, name, email, password);
        this.address = address;
    }

    public void addToCart(Product p) { cart.merge(p, 1, Integer::sum); }
    public void removeFromCart(Product p) { cart.remove(p); }
    public double cartTotal() {
        return cart.entrySet().stream().mapToDouble(e -> e.getKey().getPrice() * e.getValue()).sum();
    }
    public boolean isFavorite(Product p) { return favorites.contains(p); }
    public void toggleFavorite(Product p) { if (!favorites.remove(p)) favorites.add(p); }

    public void placeOrder(Installment installment) {
        if (cart.isEmpty()) return;
        orders.add(0, new Order(cart, installment.total(cartTotal()), installment));
        cart.clear();
    }

    public String getAddress() { return address; }
    public Map<Product, Integer> getCart() { return Collections.unmodifiableMap(cart); }
    public Set<Product> getFavorites() { return Collections.unmodifiableSet(favorites); }
    public List<Order> getOrders() { return Collections.unmodifiableList(orders); }
}
