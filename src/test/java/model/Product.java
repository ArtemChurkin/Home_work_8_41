package model;

public class Product {

    private String name;
    private String category;
    private double price;
    private int quantity;
    private boolean available;

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isAvailable() {
        return available;
    }
}