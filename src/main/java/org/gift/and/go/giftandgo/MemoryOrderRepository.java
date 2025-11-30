package org.gift.and.go.giftandgo;

import org.gift.and.go.giftandgo.model.Order;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MemoryOrderRepository implements OrderRepository {
    // in future replace implementation with db access

    private final Map<String, Order> orders = new HashMap<>();

    public List<Order> getOrders() {
        return orders.values().stream().toList();
    }

    @Override
    public Order getOrder(String id) {
        return orders.get(id);
    }

    public void addOrder(Order order) {
        orders.put(order.getId(), order);
    }
}
