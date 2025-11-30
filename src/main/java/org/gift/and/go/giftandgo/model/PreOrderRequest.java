package org.gift.and.go.giftandgo.model;

import java.util.Map;

public class PreOrderRequest {

    private Map<String, Integer> skuQuantityMap;
    private CollectionType collectionType;

    public PreOrderRequest(Map<String, Integer> skuQuantityMap, CollectionType collectionType) {
        this.skuQuantityMap = skuQuantityMap;
        this.collectionType = collectionType;
    }

    public PreOrderRequest() {
    }

    public Map<String, Integer> getSkuQuantityMap() {
        return skuQuantityMap;
    }

    public void setSkuQuantityMap(Map<String, Integer> skuQuantityMap) {
        this.skuQuantityMap = skuQuantityMap;
    }

    public CollectionType getCollectionType() {
        return collectionType;
    }

    public void setCollectionType(CollectionType collectionType) {
        this.collectionType = collectionType;
    }
}
