package eticaret.view;

import eticaret.App;
import eticaret.model.Account;
import java.security.SecureRandom;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class ForgotPasswordView extends VBox {
    private String code;
    private Account target;

    public ForgotPasswordView(App app) {
        super(12);
        TextField mail = new TextField();
        mail.setPromptText("Kayıtlı e-posta");
        TextField codeField = new TextField();
        codeField.setPromptText("6 haneli doğrulama kodu");
        PasswordField newPass = new PasswordField();
        newPass.setPromptText("Yeni şifre");

        VBox step2 = new VBox(10, codeField, newPass);
        step2.setVisible(false);
        step2.getChildren().add(Ui.button("Şifreyi Değiştir", () -> {
            if (!codeField.getText().trim().equals(code)) Ui.info("Kod hatalı.");
            else if (newPass.getText().length() < 4) Ui.info("Şifre en az 4 karakter olmalı.");
            else {
                target.setPassword(newPass.getText());
                Ui.info("Şifreniz güncellendi.");
                app.showLogin();
            }
        }));

        Button send = Ui.button("Kod Gönder", () -> {
            target = app.getStore().findByEmail(mail.getText().trim()).orElse(null);
            step2.setVisible(target != null);
            if (target == null) {
                Ui.info("Bu e-posta kayıtlı değil.");
                return;
            }
            code = String.valueOf(100000 + new SecureRandom().nextInt(900000));
            Ui.info("(Simülasyon) " + target.getEmail() + " adresine kod gönderildi: " + code);
        });

        VBox card = new VBox(10, mail, send, step2, Ui.button("Girişe Dön", app::showLogin));
        card.getStyleClass().add("card");
        card.setMaxWidth(340);
        setAlignment(Pos.CENTER);
        getChildren().addAll(Ui.label("Şifremi Unuttum", "title"), card);
    }
}
