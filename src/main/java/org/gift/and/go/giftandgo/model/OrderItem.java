package org.gift.and.go.giftandgo.model;

public class OrderItem {

    private String itemSku;
    private Item item;
    private int quantity;
    private double totalCost;

    public OrderItem(Item item, int quantity) {
        this.itemSku = item.getSkuCode();
        this.item = item;
        this.quantity = quantity;
        this.totalCost = item.getPrice() * quantity;
    }

    public String getItemSku() {
        return itemSku;
    }

    public void setItemSku(String itemSku) {
        this.itemSku = itemSku;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }
}
