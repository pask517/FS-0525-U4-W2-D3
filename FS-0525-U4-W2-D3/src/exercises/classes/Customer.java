package exercises.classes;

public class Customer {
    private static int contatoreId = 1;
    private final int id;
    private String name;
    private int tier;

    public Customer(String name, int tier) {
        this.id = contatoreId;
        contatoreId++;
        this.name = name;
        this.tier = tier;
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
