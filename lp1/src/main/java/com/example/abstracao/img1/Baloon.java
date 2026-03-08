package com.example.abstracao.img1;

public class Baloon {
    String color;
    double size;
    String material;

    public Baloon() {
    }

    public Baloon(String color, double size, String material) {
        this.color = color;
        this.size = size;
        this.material = material;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String inflate() {
        return "Inflating the baloon...";
    }

    public String pop() {
        return "Popping the baloon... Boom!";
    }

    public String fly() {
        return "The baloon is flying!";
    }
}