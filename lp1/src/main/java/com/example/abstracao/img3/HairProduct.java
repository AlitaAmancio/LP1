package com.example.abstracao.img3;

public class HairProduct {
    String name;
    int price;
    String category;

    public HairProduct() {
    }

    public HairProduct(String name, int price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String useProduct() {
        return "Using hair product " + this.name + " (" + this.category + ")";
    }

    public String displayInfo() {
        return "Hair Product: " + this.name + "\nPrice: $" + this.price + "\nCategory: " + this.category;
    }

    public int discountPrice(double discountPercentage) {
        return (int) (this.price * (1 - discountPercentage / 100));
    }
}
