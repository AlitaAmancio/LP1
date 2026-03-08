package com.example.abstracao.img2;

public class Stand {
    String name;
    String location;
    double price;

    public Stand() {
    }

    public Stand(String name, String location, double price) {
        this.name = name;
        this.location = location;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String open() {
        return "Opening the stand at " + this.location + "...";
    }

    public String close() {
        return "Closing the stand at " + this.location + "...";
    }

    public String sellFruit(Fruit item) {
        return "Selling " + item.getName() + " for $" + this.price + "...";
    }
}
