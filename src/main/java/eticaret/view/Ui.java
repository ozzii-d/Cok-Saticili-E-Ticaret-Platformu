package eticaret.view;

import eticaret.model.Installment;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.StackPane;

final class Ui {
    static String money(double v) { return String.format(Locale.forLanguageTag("tr-TR"), "%,.2f TL", v); }
    static String date(LocalDate d) { return d.format(DateTimeFormatter.ofPattern("dd.MM.yyyy")); }

    static String installment(Installment i, double price) {
        if (i.getCount() == 1) return i + ": " + money(price);
        return i + ": " + i.getCount() + " x " + money(i.monthly(price)) + " (toplam " + money(i.total(price)) + ")";
    }

    static Label label(String text, String style) {
        Label l = new Label(text);
        l.getStyleClass().add(style);
        l.setWrapText(true);
        return l;
    }

    static Button button(String text, Runnable action) {
        Button b = new Button(text);
        b.setOnAction(e -> action.run());
        return b;
    }

    /** Dosya varsa resmi gösterir, yoksa boş bir kutu gösterir. */
    static Node image(String path, double w, double h) {
        StackPane box = new StackPane();
        box.getStyleClass().add("image-box");
        box.setMinSize(w, h);
        box.setMaxSize(w, h);
        File file = new File(path);
        if (file.isFile()) {
            ImageView view = new ImageView(new Image(file.toURI().toString()));
            view.setFitWidth(w);
            view.setFitHeight(h);
            view.setPreserveRatio(true);
            box.getChildren().add(view);
        } else {
            box.getChildren().add(new Label("Resim yok"));
        }
        return box;
    }

    static void info(String message) {
        new Alert(Alert.AlertType.INFORMATION, message).showAndWait();
    }
}
