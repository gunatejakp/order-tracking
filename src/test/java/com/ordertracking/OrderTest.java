package com.ordertracking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @Test
    void testOrderCreation() {
        Order order = new Order("ORD1");
        assertEquals("CREATED", order.getStatus());
    }

    @Test
    void testShipping() {
        Order order = new Order("ORD1");
        order.ship();
        assertEquals("SHIPPED", order.getStatus());
    }

    @Test
    void testDelivery() {
        Order order = new Order("ORD1");
        order.ship();
        order.deliver();
        assertEquals("DELIVERED", order.getStatus());
    }

    @Test
    void testInvalidDelivery() {
        Order order = new Order("ORD1");
        assertThrows(IllegalStateException.class, () -> {
            order.deliver();
        });
    }

    @Test
    void testCancel() {
        Order order = new Order("ORD1");
        order.cancel();
        assertEquals("CANCELLED", order.getStatus());
    }

    @Test
    void testCancelAfterDelivery() {
        Order order = new Order("ORD1");
        order.ship();
        order.deliver();
        assertThrows(IllegalStateException.class, () -> {
            order.cancel();
        });
    }
}