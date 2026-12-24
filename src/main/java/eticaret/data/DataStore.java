package eticaret.data;

import eticaret.model.*;
import java.util.*;

/** Veritabanı yerine bellekte tutulan örnek veriler. */
public class DataStore {
    private final List<Account> accounts = new ArrayList<>();
    private final List<Product> products = new ArrayList<>();

    public DataStore() {
        Seller tekno = new Seller("S200", "Mehmet Kaya", "teknoshop@mail.com", "1234", "TeknoShop", 4.7);
        Seller moda = new Seller("S201", "Ayşe Demir", "modaevi@mail.com", "1234", "Moda Evi", 4.5);
        accounts.add(new Customer("C100", "Ali Yılmaz", "ali@mail.com", "1234", "Kadıköy / İstanbul"));
        accounts.add(tekno);
        accounts.add(moda);

        // RESİMLER: üçüncü parametreye dosya yolunu yazın (ör. "images/laptop.jpg" veya tam yol)
        products.add(new Product("Kablosuz Kulaklık", 1499.90, "images/kulaklik.jpg",
                "Bluetooth 5.3\n30 saat pil ömrü\nAktif gürültü engelleme", 1, tekno)
                .addReview("Zeynep", 5, "Ses kalitesi çok iyi.")
                .addReview("Can", 4, "Pili uzun gidiyor."));
        products.add(new Product("Dizüstü Bilgisayar", 32999.00, "images/laptop.jpg",
                "15.6 inç ekran\n16 GB RAM\n512 GB SSD", 3, tekno)
                .addReview("Emre", 4, "Okul için yeterli."));
        products.add(new Product("Akıllı Saat", 2799.50, "images/saat.jpg",
                "Nabız ölçer\nSuya dayanıklı\n7 gün pil ömrü", 2, tekno));
        products.add(new Product("Sırt Çantası", 649.90, "images/canta.jpg",
                "25 litre\nSu geçirmez kumaş\nLaptop bölmesi", 1, moda)
                .addReview("Elif", 5, "Çok kullanışlı."));
        products.add(new Product("Spor Ayakkabı", 1899.00, "images/ayakkabi.jpg",
                "Numara: 42\nFileli üst yüzey\nHafif taban", 2, moda)
                .addReview("Burak", 3, "Kalıbı biraz dar."));
    }

    public Optional<Account> login(String idOrEmail, String password, Class<? extends Account> type) {
        return accounts.stream()
                .filter(type::isInstance)
                .filter(a -> a.matches(idOrEmail) && a.checkPassword(password))
                .findFirst();
    }

    public Optional<Account> findByEmail(String email) {
        return accounts.stream().filter(a -> a.getEmail().equalsIgnoreCase(email)).findFirst();
    }

    public List<Product> getProducts() { return Collections.unmodifiableList(products); }
}
