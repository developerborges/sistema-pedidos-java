package Entities;

public class Product {
    private String name;
    private Double price;

    public Product(){}
    public Product(String productName, Double price){
        this.name = productName;
        this.price = price;
    }

    public String getName() {
        return name;
    }
    public void setName(String productName) {
        this.name = productName;
    }

    public Double getPrice() {
        return price;
    }
    public void setPrice(Double price) {
        this.price = price;
    }
}
