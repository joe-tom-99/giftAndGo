package org.gift.and.go.giftandgo.model;

public class Item {

    private String skuCode;
    private String colour;
    private double price;
    private ItemCategory category;
    private Size size;

    public Item(String skuCode, String colour, Size size, double price, ItemCategory category) {
        this.skuCode = skuCode;
        this.colour = colour;
        this.size = size;
        this.price = price;
        this.category = category;
    }

    public String getSkuCode() {
        return skuCode;
    }

    public void setSkuCode(String skuCode) {
        this.skuCode = skuCode;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ItemCategory getCategory() {
        return category;
    }

    public void setCategory(ItemCategory category) {
        this.category = category;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }
}
