package eticaret.view;

import eticaret.App;
import eticaret.model.*;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class LoginView extends VBox {
    public LoginView(App app) {
        super(16);
        TabPane tabs = new TabPane(
                new Tab("Kullanıcı Girişi", form(app, Customer.class)),
                new Tab("Satıcı Girişi", form(app, Seller.class)));
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.setMaxWidth(340);
        setAlignment(Pos.CENTER);
        getChildren().addAll(Ui.label("Pazaryeri", "title"), tabs);
    }

    private VBox form(App app, Class<? extends Account> type) {
        TextField user = new TextField();
        user.setPromptText("ID veya e-posta");
        PasswordField pass = new PasswordField();
        pass.setPromptText("Şifre");
        Button login = Ui.button("Giriş Yap", () ->
                app.getStore().login(user.getText().trim(), pass.getText(), type)
                        .ifPresentOrElse(app::showPanel, () -> Ui.info("ID/e-posta veya şifre hatalı.")));
        pass.setOnAction(e -> login.fire());
        Hyperlink forgot = new Hyperlink("Şifremi unuttum");
        forgot.setOnAction(e -> app.showForgotPassword());
        VBox box = new VBox(10, user, pass, login, forgot);
        box.getStyleClass().add("card");
        return box;
    }
}
