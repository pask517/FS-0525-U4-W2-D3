package exercises.classes;

public class Product {
    private static int contatoreId=1;
    private final int id;
    private String name;
    private Categories category;
    private double price;

    public Product(String name,Categories category,double price){
        this.name=name;
        this.category=category;
        this.price=price;
        this.id=contatoreId;
        contatoreId++;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Categories getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category=" + category +
                ", price=" + price +
                '}';
    }
}
