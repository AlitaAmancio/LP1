package com.example.abstracao.img1;

public class Person {
    String name;
    int age;
    double height;
    
    public Person() {
    }

    public Person(String name, int age, double height) {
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

    public String browseStore() {
        return "Browsing the store...";
    }

    public String buyItem(Product item) {
        return "Buying " + item.getName() + "...";
    }
    
}
