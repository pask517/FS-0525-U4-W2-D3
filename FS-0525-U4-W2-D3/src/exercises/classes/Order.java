package exercises.classes;

import java.time.LocalDate;
import java.util.List;

public class Order {
    private static int contatoreId = 1;
    private final int id;
    private Status status;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private List<Product> products;
    private Customer customer;

    public Order(Status status, Customer customer, List<Product> products) {
        this.status = status;
        this.customer = customer;
        this.id = contatoreId;
        contatoreId++;
        this.orderDate = order();
        this.products = products;
    }

    public LocalDate order() {
        return LocalDate.now();
    }
}
