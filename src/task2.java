import java.util.*;

class Product {
    int id;
    String name;
    double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Product))
            return false;

        Product p = (Product) obj;
        return id == p.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class ShoppingCart {
    HashMap<Product, Integer> cart = new HashMap<>();

    public void addProduct(Product p, int quantity) {
        cart.put(p, cart.getOrDefault(p, 0) + quantity);
    }

    public void updateQuantity(Product p, int quantity) {
        if (cart.containsKey(p))
            cart.put(p, quantity);
    }

    public void reduceQuantity(Product p, int quantity) {
        if (cart.containsKey(p)) {
            int current = cart.get(p);

            if (current <= quantity)
                cart.remove(p);
            else
                cart.put(p, current - quantity);
        }
    }

    public void removeProduct(Product p) {
        cart.remove(p);
    }

    public double totalCost() {
        double total = 0;

        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            total += entry.getKey().price * entry.getValue();
        }

        return total;
    }

    public int totalItems() {
        int total = 0;

        for (int qty : cart.values()) {
            total += qty;
        }

        return total;
    }

    public void displayCart() {
        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            Product p = entry.getKey();

            System.out.println(
                    p.id + " " +
                            p.name + " x " +
                            entry.getValue() +
                            " = " +
                            (p.price * entry.getValue())
            );
        }

        System.out.println("Total Items: " + totalItems());
        System.out.println("Total Cost: " + totalCost());
    }
}

public class task2 {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        Product laptop = new Product(101, "Laptop", 100000);
        Product mouse = new Product(102, "Mouse", 2000);
        Product keyboard = new Product(103, "Keyboard", 5000);

        cart.addProduct(laptop, 1);
        cart.addProduct(mouse, 3);
        cart.addProduct(keyboard, 2);

        cart.updateQuantity(mouse, 5);
        cart.reduceQuantity(keyboard, 1);

        cart.displayCart();

        cart.removeProduct(mouse);

        System.out.println();
        cart.displayCart();
    }
}