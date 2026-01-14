package exercises.exercise2;

import exercises.classes.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        Product product1 = new Product("Harry Potter", Categories.BOOKS, 145);
        Product product2 = new Product("Iphone 16", Categories.BOYS, 140);
        Product product3 = new Product("The great Gatsby", Categories.BOOKS, 80);
        Product product4 = new Product("Toy", Categories.BABY, 120);
        Product product5 = new Product("Lord of the rings", Categories.BOOKS, 120);
        Product product6 = new Product("Toy2", Categories.BABY, 120);

        List<Product> products = new ArrayList<>();

        Customer andrea = new Customer("Andrea", 2);
        Customer roberto=new Customer("Roberto",2);
        products.add(product1);
        products.add(product2);
        products.add(product3);
        products.add(product4);
        products.add(product5);
        products.add(product6);

        Order order = new Order(Status.PREPARANDO, andrea, products);

        Stream<Order>babyOrder


    }
}
