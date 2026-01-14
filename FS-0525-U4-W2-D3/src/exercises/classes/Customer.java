package exercises.classes;

public class Customer {
    private static int contatoreId=1;
    private final int id;
    private String name;

    public Customer(String name){
        this.id=contatoreId;
        contatoreId++;
        this.name=name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
