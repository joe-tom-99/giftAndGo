package org.gift.and.go.giftandgo;

import org.gift.and.go.giftandgo.model.CollectionConstraints;
import org.gift.and.go.giftandgo.model.CollectionType;
import org.gift.and.go.giftandgo.model.Order;
import org.gift.and.go.giftandgo.model.PreOrderRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class PreOrderController {

    PreOrderService preOrderService;

    public PreOrderController(PreOrderService preOrderService) {
        this.preOrderService = preOrderService;
    }

    @PostMapping("/api/pre-order")
    public Order preOder(@RequestBody PreOrderRequest request) {
            return preOrderService.createPreOrder(request);

    }

    @GetMapping("/api/constraints/{type}")
    public List<CollectionConstraints> getConstraints(@PathVariable CollectionType type) {
        return preOrderService.getConstraints(type);
    }
}
