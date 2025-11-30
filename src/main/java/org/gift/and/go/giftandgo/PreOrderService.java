package org.gift.and.go.giftandgo;

import org.gift.and.go.giftandgo.model.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class PreOrderService {

    private final OrderRepository orderRepository;

    public PreOrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }


    public Order createPreOrder(PreOrderRequest request) {
        List<Item> items = request.getSkuQuantityMap().keySet().stream()
                .map(sku -> Objects.requireNonNull(ItemCatalogue.getItemBySku(sku)))
                .toList();

        if (!isValidPreOrder(items, request)) throw new IllegalArgumentException("Pre order request is invalid");

        List<OrderItem> orderItems = items.stream()
                .map(item -> new OrderItem(item, request.getSkuQuantityMap().get(item.getSkuCode())))
                .toList();

        Order order = new Order(OrderType.PRE_ORDER, orderItems);
        orderRepository.addOrder(order);
        return order;
    }

    public boolean isValidPreOrder(List<Item> items, PreOrderRequest request) {
        List<CollectionConstraints> constraints = CollectionCatalogue.getConstraintsByType(request.getCollectionType());
        return constraints.stream().allMatch(constraint -> constraint.meetsConstraints(items, request.getSkuQuantityMap()));
    }

    public List<CollectionConstraints> getConstraints(CollectionType type) {
        return CollectionCatalogue.getConstraintsByType(type);
    }
}
