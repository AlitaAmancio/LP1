package com.example;

import com.example.abstracao.img1.Baloon;
import com.example.abstracao.img1.Person;
import com.example.abstracao.img1.Product;
import com.example.abstracao.img2.Fruit;
import com.example.abstracao.img2.Seller;
import com.example.abstracao.img2.Stand;
import com.example.abstracao.img3.Client;
import com.example.abstracao.img3.HairProduct;
import com.example.abstracao.img3.Hairdresser;

public class Main {
    public static void main(String[] args) {
        printSection("IMG 1 - Pessoa, Produto e Balão");

        Person alice = new Person("Alice", 30, 165.5);
        Product laptop = new Product("Laptop", 999.99, 10);
        Baloon partyBaloon = new Baloon("Red", 3.5, "Latex");

        System.out.println(alice.sayHi());
        System.out.println(alice.browseStore());
        System.out.println(alice.buyItem(laptop));

        System.out.println(laptop.displayInfo());
        System.out.println(laptop.checkStock());
        System.out.println(laptop.applyDiscount(10));

        System.out.println(partyBaloon.inflate());
        System.out.println(partyBaloon.fly());
        System.out.println(partyBaloon.pop());

        printSection("IMG 2 - Vendedor, Fruta e Barraca");

        Seller bob = new Seller("Bob", 25, 180.0);
        Seller mary = new Seller("Mary", 30, 160.0);
        Fruit apple = new Fruit("Apple", "Red", 0.5);
        Fruit banana = new Fruit("Banana", "Yellow", 0.3);
        Stand fruitStand = new Stand("Fruit Stand", "123 Main St", 0.5);
        Stand vegetableStand = new Stand("Vegetable Stand", "456 Elm St", 0.3);

        System.out.println(bob.sayHi());
        System.out.println("Comparação de idade (Bob x Mary): " + bob.compareAge(mary));
        System.out.println(bob.offerFruit(apple));
        
        System.out.println("Comparação de peso (Apple x Banana): " + apple.compareWeight(banana));
        System.out.println(apple.peel());
        System.out.println(apple.eat());
        
        System.out.println(vegetableStand.open());
        System.out.println(fruitStand.sellFruit(apple));
        System.out.println(vegetableStand.close());

        printSection("IMG 3 - Cliente, Cabeleireiro e Produto Capilar");

        Client carol = new Client("Carol", 28, "Curly");
        Hairdresser dave = new Hairdresser("Dave", "Green", 10);
        HairProduct skala = new HairProduct("Skala", 49, "Conditioner");

        System.out.println(carol.introduce());
        System.out.println(carol.requestHaircut(dave));
        System.out.println(carol.pay(100));
        
        System.out.println(dave.greetClient(carol));
        System.out.println(dave.offerAdvice());
        System.out.println(dave.cutHair());

        System.out.println(skala.discountPrice(20));
        System.out.println(skala.displayInfo());
        System.out.println(skala.useProduct());
    }

    private static void printSection(String title) {
        System.out.println("\n==============================");
        System.out.println(title);
        System.out.println("==============================");
    }
}