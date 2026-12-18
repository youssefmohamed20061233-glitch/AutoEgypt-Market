package com.example.usedcars.model;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Model class representing a single used car listing.
 * Implements Serializable so a Car object can be passed between Activities via Intent extras.
 */
public class Car implements Serializable {

    private static final long serialVersionUID = 1L;

    private String brand;
    private String model;
    private int year;
    private double price;
    private String description;
    private int imageResId;
    private String sellerName;
    private String sellerPhone;

    public Car(String brand, String model, int year, double price,
               String description, int imageResId, String sellerName, String sellerPhone) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.description = description;
        this.imageResId = imageResId;
        this.sellerName = sellerName;
        this.sellerPhone = sellerPhone;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getSellerName() {
        return sellerName;
    }

    public String getSellerPhone() {
        return sellerPhone;
    }

    /**
     * Combines brand and model into a single display title (e.g., "Toyota Corolla").
     */
    public String getFullName() {
        return brand + " " + model;
    }

    /**
     * Formats the price with comma separators and EGP currency suffix (e.g., "880,000 EGP").
     */
    public String getFormattedPrice() {
        NumberFormat formatter = NumberFormat.getNumberInstance(Locale.US);
        formatter.setMaximumFractionDigits(0);
        return formatter.format(price) + " EGP";
    }
}
