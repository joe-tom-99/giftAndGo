package org.gift.and.go.giftandgo;

import org.gift.and.go.giftandgo.model.Order;

import java.util.List;

public interface OrderRepository {

    List<Order> getOrders();

    Order getOrder(String id);

    void addOrder(Order order);
}
