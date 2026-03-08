package com.example.abstracao.img2;

public class Fruit {
    String name;
    String color;
    double weight;

    public Fruit() {
    }

    public Fruit(String name, String color, double weight) {
        this.name = name;
        this.color = color;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String eat() {
        return "Eating the " + this.name + "... Delicious!";
    }

    public String peel() {
        return "Peeling the " + this.name + "...";
    }

    public String compareWeight(Fruit other) {
        if (this.weight > other.getWeight()) {
            return this.name + " is heavier than " + other.getName();
        } else if (this.weight < other.getWeight()) {
            return this.name + " is lighter than " + other.getName();
        } else {
            return this.name + " and " + other.getName() + " have the same weight";
        }
    }
}
