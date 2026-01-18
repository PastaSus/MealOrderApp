package com.example.mealorderapp;

import java.io.Serializable;

// Serializable allows us to pass this object between Activities
public class Meal implements Serializable {
    private String name;
    private String description;
    private double price;
    private int quantity;
    private int saltiness;
    private int spiciness;
    private boolean hasSoup;
    private int imageResource; // Resource ID for the meal image

    public Meal(String name, String description, double price, int imageResource) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageResource = imageResource;
    }

    // Getters and Setters
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public int getSaltiness() { return saltiness; }
    public void setSaltiness(int saltiness) { this.saltiness = saltiness; }
    public int getSpiciness() { return spiciness; }
    public void setSpiciness(int spiciness) { this.spiciness = spiciness; }
    public boolean isHasSoup() { return hasSoup; }
    public void setHasSoup(boolean hasSoup) { this.hasSoup = hasSoup; }
    public int getImageResource() { return imageResource; }
}