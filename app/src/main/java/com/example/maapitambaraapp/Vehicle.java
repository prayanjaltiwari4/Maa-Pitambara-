package com.example.maapitambaraapp;

/**
 * Representing the Vehicle data structure.
 */
public class Vehicle {
    private final int image;
    private final String name;
    private final String description;
    private final String price;
    private final String oldPrice;

    public Vehicle(int image, String name, String description, String price, String oldPrice) {
        this.image = image;
        this.name = name;
        this.description = description;
        this.price = price;
        this.oldPrice = oldPrice;
    }

    public int getImage() { return image; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getPrice() { return price; }
    public String getOldPrice() { return oldPrice; }
}
