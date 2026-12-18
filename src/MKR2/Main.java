package MKR2;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class Tovar {
    String name;
    double price;
    double rating;

    public Tovar(String name, double price, double rating) {
        this.name = name;
        this.price = price;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return name + " (ціна: " + price + " грн, рейтинг: " + rating + ")";
    }
}

class Category {
    String category_name;
    Tovar[] category_products;

    public Category(String category_name, Tovar[] category_products) {
        this.category_name = category_name;
        this.category_products = category_products;
    }
}

class Basket {
    Tovar[] purchased_goods;

    public Basket(Tovar[] purchased_goods) {
        this.purchased_goods = purchased_goods;
    }
}

class User {
    String login;
    String password;
    Basket basket;

    public User(String login, String password, Basket basket) {
        this.login = login;
        this.password = password;
        this.basket = basket;
    }
}

public class Main {
    public static void main(String[] args) {
        Tovar t1 = new Tovar("Ноутбук", 32000.0, 4.9);
        Tovar t2 = new Tovar("Мишка", 1200.0, 4.7);
        Tovar t3 = new Tovar("Футболка", 850.0, 4.5);
        Tovar t4 = new Tovar("Кросівки", 3400.0, 4.8);

        Category electronics = new Category("Електроніка", new Tovar[]{t1, t2});
        Category clothes = new Category("Одяг та взуття", new Tovar[]{t3, t4});

        Basket userBasket = new Basket(new Tovar[]{t1, t4});
        User user = new User("admin", "12345", userBasket);

        List<String> purchaseHistory = new ArrayList<>();
        purchaseHistory.add("Користувач: " + user.login);
        purchaseHistory.add("Куплені товари:");
        for (Tovar item : user.basket.purchased_goods) {
            purchaseHistory.add("- " + item.toString());
        }

        try (FileWriter writer = new FileWriter("purchased_goods.txt")) {
            for (String line : purchaseHistory) {
                writer.write(line + System.lineSeparator());
            }
            System.out.println("Дані успішно записано у файл purchased_goods.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}