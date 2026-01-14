package exercises.classes;

import java.time.LocalDate;

public class Order {
    private static int contatoreId=1;
    private final int id;
    private Status status;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private Customer customer;
    public Order(Status status,Customer customer){
        this.status=status;
        this.customer=customer;
        this.id=contatoreId;
        contatoreId++;
        this.orderDate=order();
    }

    public LocalDate order(){
        return LocalDate.now();
    }
}
