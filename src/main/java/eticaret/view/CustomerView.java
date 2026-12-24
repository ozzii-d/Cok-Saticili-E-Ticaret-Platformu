package eticaret.view;

import eticaret.App;
import eticaret.model.*;
import java.util.Collection;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class CustomerView extends BorderPane {
    private final App app;
    private final Customer customer;

    public CustomerView(App app, Customer customer) {
        this.app = app;
        this.customer = customer;
        HBox menu = new HBox(
                Ui.button("Anasayfa", this::showHome),
                Ui.button("Favorilerim", this::showFavorites),
                Ui.button("Sepetim", this::showCart),
                Ui.button("Siparişlerim", this::showOrders),
                Ui.button("Bilgilerim", this::showProfile),
                Ui.button("Çıkış Yap", app::showLogin));
        menu.getStyleClass().add("menu");
        setTop(menu);
        showHome();
    }

    private void page(String title, Node... content) {
        VBox box = new VBox(12, Ui.label(title, "title"));
        box.getChildren().addAll(content);
        box.setPadding(new Insets(20));
        ScrollPane scroll = new ScrollPane(box);
        scroll.setFitToWidth(true);
        setCenter(scroll);
    }

    private FlowPane grid(Collection<Product> products) {
        FlowPane grid = new FlowPane(14, 14);
        for (Product p : products) {
            VBox card = new VBox(6, Ui.image(p.getImagePath(), 190, 140),
                    Ui.label(p.getName(), "bold"),
                    Ui.label(Ui.money(p.getPrice()), "price"),
                    new Label(p.getSeller().getStoreName()));
            card.getStyleClass().addAll("card", "product");
            card.setOnMouseClicked(e -> showDetail(p));
            grid.getChildren().add(card);
        }
        return grid;
    }

    private void showHome() {
        page("Anasayfa", grid(app.getStore().getProducts()));
    }

    private void showFavorites() {
        if (customer.getFavorites().isEmpty()) page("Favorilerim", new Label("Henüz favori ürününüz yok."));
        else page("Favorilerim", grid(customer.getFavorites()));
    }

    private void showDetail(Product p) {
        Seller s = p.getSeller();
        Button favorite = new Button();
        Runnable refresh = () -> favorite.setText(customer.isFavorite(p) ? "★ Favorilerden Çıkar" : "☆ Favorilere Ekle");
        refresh.run();
        favorite.setOnAction(e -> {
            customer.toggleFavorite(p);
            refresh.run();
        });
        Button add = Ui.button("Sepete Ekle", () -> {
            customer.addToCart(p);
            Ui.info("Ürün sepete eklendi.");
        });

        VBox summary = new VBox(10,
                Ui.label(Ui.money(p.getPrice()), "price"),
                new Label("Kargoya veriliş: " + Ui.date(p.shipDate())),
                new HBox(8, add, favorite),
                Ui.label("Satıcı Bilgisi", "bold"),
                new Label(s.getStoreName() + " (" + s.getId() + ")\nPuan: " + s.getRating() + " / 5\n" + s.getEmail()));

        VBox installments = new VBox(4);
        for (Installment i : Installment.values())
            installments.getChildren().add(new Label(Ui.installment(i, p.getPrice())));

        VBox reviews = new VBox(6);
        for (Review r : p.getReviews())
            reviews.getChildren().add(Ui.label("★".repeat(r.stars()) + "  " + r.author() + ": " + r.text(), "review"));
        if (p.getReviews().isEmpty()) reviews.getChildren().add(new Label("Henüz yorum yok."));

        page(p.getName(),
                new HBox(20, Ui.image(p.getImagePath(), 320, 250), summary),
                Ui.label("Ürün Özellikleri", "bold"), new Label(p.getFeatures()),
                Ui.label("Taksit Seçenekleri", "bold"), installments,
                Ui.label("Yorumlar", "bold"), reviews);
    }

    private void showCart() {
        if (customer.getCart().isEmpty()) {
            page("Sepetim", new Label("Sepetiniz boş."));
            return;
        }
        VBox rows = new VBox(8);
        customer.getCart().forEach((p, quantity) -> rows.getChildren().add(new HBox(12,
                Ui.image(p.getImagePath(), 70, 50),
                new Label(p.getName() + " x" + quantity + " = " + Ui.money(p.getPrice() * quantity)),
                Ui.button("Sil", () -> {
                    customer.removeFromCart(p);
                    showCart();
                }))));

        Label total = Ui.label("", "price");
        ComboBox<Installment> choice = new ComboBox<>();
        choice.getItems().addAll(Installment.values());
        choice.valueProperty().addListener((obs, old, i) ->
                total.setText(Ui.installment(i, customer.cartTotal())));
        choice.setValue(Installment.TEK);

        page("Sepetim", rows, choice, total, Ui.button("Siparişi Ver", () -> {
            customer.placeOrder(choice.getValue());
            showOrders();
        }));
    }

    private void showOrders() {
        VBox list = new VBox(10);
        for (Order o : customer.getOrders()) {
            VBox card = new VBox(4, Ui.label("Sipariş #" + o.getNo() + " (" + Ui.date(o.getDate()) + ")", "bold"));
            for (Order.Line l : o.getLines())
                card.getChildren().add(new Label(l.name() + " x" + l.quantity() + ", " + l.store()
                        + ", kargoya veriliş: " + Ui.date(l.shipDate())));
            card.getChildren().add(new Label(o.getInstallment() + ", toplam: " + Ui.money(o.getTotal())));
            card.getStyleClass().add("card");
            list.getChildren().add(card);
        }
        if (customer.getOrders().isEmpty()) list.getChildren().add(new Label("Henüz siparişiniz yok."));
        page("Siparişlerim", list);
    }

    private void showProfile() {
        page("Bilgilerim",
                new Label("ID: " + customer.getId()),
                new Label("Ad Soyad: " + customer.getName()),
                new Label("E-posta: " + customer.getEmail()),
                new Label("Adres: " + customer.getAddress()));
    }
}
