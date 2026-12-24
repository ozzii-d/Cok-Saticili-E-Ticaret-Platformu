package eticaret.view;

import eticaret.App;
import eticaret.model.Seller;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/** Satıcı paneli sonraki aşamada doldurulacak. */
public class SellerView extends VBox {
    public SellerView(App app, Seller seller) {
        super(12);
        setAlignment(Pos.CENTER);
        getChildren().addAll(
                Ui.label("Hoş geldiniz, " + seller.getStoreName(), "title"),
                new Label("Satıcı paneli sonraki aşamada eklenecek."),
                Ui.button("Çıkış Yap", app::showLogin));
    }
}
