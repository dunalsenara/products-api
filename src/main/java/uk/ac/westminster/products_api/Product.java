package uk.ac.westminster.products_api;

public abstract class Product {

    //Tutorial 2: Product encapsulated with private fields and getters

    private Long id;
    private String name;
    private double price;

    public Product() {}

    public Product(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public abstract String getSummary();

    //Tutorial 2: Product encapsulated with private fields and getters

    public Long getId() { return id; }
    //Tutorial 2: verified getter removal drops the field from JSON
    public String getName() { return name; }
    public double getPrice() { return price; }

    //Tutorial 3: Give three new public setters to Product.java

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Tutorial 8 - Activity 1 (Task 5)
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }
}