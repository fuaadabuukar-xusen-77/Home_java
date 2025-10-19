// File: Main.java
import java.util.Scanner;

class Products {
    private String id;
    private String name;
    private double price;
    private double discount;

    // Constructor
    public Products(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }

    // Calculate price after discount
    public double priceAfterDiscount() {
        return price - (price * discount / 100);
    }

    // Calculate final price after adding 5% VAT
    public double finalPrice() {
        double afterDiscount = priceAfterDiscount();
        return afterDiscount + (afterDiscount * 0.05);
    }
}

