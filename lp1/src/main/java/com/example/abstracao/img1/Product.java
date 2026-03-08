package com.example.abstracao.img1;

public class Product {
    String name;
    double price;
    int quantity;

    public Product() {     
    }

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String displayInfo() {
        return "Product: " + name + ", Price: $" + price + ", Quantity: " + quantity;
    }

    public String applyDiscount(double discount) {
        double discountedPrice = price - (price * discount / 100);
        return "Applying " + discount + "% discount. New price: $" + discountedPrice;
    }

    public String checkStock() {
        if (quantity > 0) {
            return "In stock: " + quantity + " units available.";
        } else {
            return "Out of stock.";
        }
    }
}
