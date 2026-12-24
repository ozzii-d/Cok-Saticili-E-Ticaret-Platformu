package eticaret;

import eticaret.data.DataStore;
import eticaret.model.*;
import eticaret.view.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    private final DataStore store = new DataStore();
    private Scene scene;

    @Override
    public void start(Stage stage) {
        scene = new Scene(new LoginView(this), 960, 680);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        stage.setTitle("Çok Satıcılı E-Ticaret Platformu");
        stage.setScene(scene);
        stage.show();
    }

    public DataStore getStore() { return store; }
    public void showLogin() { scene.setRoot(new LoginView(this)); }
    public void showForgotPassword() { scene.setRoot(new ForgotPasswordView(this)); }

    public void showPanel(Account account) {
        if (account instanceof Customer c) scene.setRoot(new CustomerView(this, c));
        else scene.setRoot(new SellerView(this, (Seller) account));
    }
}
