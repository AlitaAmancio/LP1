package com.example.abstracao.img3;

public class Client {
    String name;
    int age;
    String preferredStyle;

    public Client() {
    }
    
    public Client(String name, int age, String preferredStyle) {
        this.name = name;
        this.age = age;
        this.preferredStyle = preferredStyle;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPreferredStyle() {
        return preferredStyle;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPreferredStyle(String preferredStyle) {
        this.preferredStyle = preferredStyle;
    }

    public String requestHaircut(Hairdresser stylist) {
        return this.name + " is requesting a haircut from " + stylist.getName() + "...";
    }

    public String pay(double amount) {
        return this.name + " paid $" + amount;
    }

    public String introduce() {
        return "Hi! My name is " + this.name + ", I'm " + this.age + " years old, and I prefer " + this.preferredStyle + " hairstyles.";
    }
    
}