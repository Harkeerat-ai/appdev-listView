package com.example.listview;

// Model class: one object = one fruit = one row in the list
public class Fruit {

    private final String name;
    private final String category;
    private final int price;
    private final boolean inStock;

    public Fruit(String name, String category, int price, boolean inStock) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.inStock = inStock;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getPrice() {
        return price;
    }

    public boolean isInStock() {
        return inStock;
    }
}
