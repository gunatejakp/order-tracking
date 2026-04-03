package com.ordertracking;

public class Order {

    private String orderId;
    private String status;

    // Constructor
    public Order(String orderId) {
        this.orderId = orderId;
        this.status = "CREATED";
    }

    public String getStatus() {
        return status;
    }

    public void ship() {
        if (!status.equals("CREATED")) {
            throw new IllegalStateException("Order cannot be shipped");
        }
        status = "SHIPPED";
    }

    public void deliver() {
        if (!status.equals("SHIPPED")) {
            throw new IllegalStateException("Order cannot be delivered");
        }
        status = "DELIVERED";
    }

    public void cancel() {
        if (status.equals("DELIVERED")) {
            throw new IllegalStateException("Delivered order cannot be cancelled");
        }
        status = "CANCELLED";
    }

    public void printDetails() {
        System.out.println("Order ID: " + orderId + ", Status: " + status);
    }

    // ✅ ADD THIS MAIN METHOD
    public static void main(String[] args) {
        Order order = new Order("ORD123");

        order.printDetails();

        order.ship();
        order.printDetails();

        order.deliver();
        order.printDetails();
    }
}