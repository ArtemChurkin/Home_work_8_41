package model;

import java.util.List;

public class Order {

    private int orderId;
    private String status;
    private double totalPrice;
    private Customer customer;
    private Delivery delivery;
    private List<Product> items;

    public int getOrderId() {
        return orderId;
    }

    public String getStatus() {
        return status;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Delivery getDelivery() {
        return delivery;
    }

    public List<Product> getItems() {
        return items;
    }
}