package org.gift.and.go.giftandgo.model;

import java.util.List;
import java.util.Map;

public class CollectionConstraints {

    private CollectionType type;
    private ItemCategory itemCategory;
    private int requiredQuantity;

    public CollectionConstraints(CollectionType type, ItemCategory itemCategory, int requiredQuantity) {
        this.type = type;
        this.itemCategory = itemCategory;
        this.requiredQuantity = requiredQuantity;
    }

    public CollectionType getType() {
        return type;
    }

    public void setType(CollectionType type) {
        this.type = type;
    }

    public ItemCategory getItemCategory() {
        return itemCategory;
    }

    public void setItemCategory(ItemCategory itemCategory) {
        this.itemCategory = itemCategory;
    }

    public int getRequiredQuantity() {
        return requiredQuantity;
    }

    public void setRequiredQuantity(int requiredQuantity) {
        this.requiredQuantity = requiredQuantity;
    }

    public boolean meetsConstraints(List<Item> items, Map<String, Integer> quantityMap) {
        return items.stream()
                .filter(item -> itemCategory.equals(item.getCategory()))
                .mapToInt(item -> quantityMap.get(item.getSkuCode()))
                .sum() == requiredQuantity;
    }
}
