package com.example.abstracao.img2;

public class Seller {
    String name;
    int age;
    double height;
    
    public Seller() {
    }

    public Seller(String name, int age, double height) {
        this.name = name;
        this.age = age;
        this.height = height;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }
    
    public String sayHi() {
        return "Hi! My name is "  + this.name + "!";
    }

    public String offerFruit(Fruit item) {
        return "Offering " + item.getName() + "...";
    }

    public String compareAge(Seller other) {
        if (this.age > other.getAge()) {
            return this.name + " is older than " + other.getName();
        } else if (this.age < other.getAge()) {
            return this.name + " is younger than " + other.getName();
        } else {
            return this.name + " and " + other.getName() + " are the same age";
        }
    }
}
