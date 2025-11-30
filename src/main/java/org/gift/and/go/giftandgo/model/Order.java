package org.gift.and.go.giftandgo.model;

import java.util.List;
import java.util.UUID;

public class Order {

    private String id;

    private OrderType orderType;
    private List<OrderItem> orderItems;

    public Order(OrderType orderType, List<OrderItem> orderItems) {
        this.id = UUID.randomUUID().toString();
        this.orderType = orderType;
        this.orderItems = orderItems;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }
}
