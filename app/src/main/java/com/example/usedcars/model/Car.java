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
    private int mileageKm;
    private String gearbox;
    private String fuel;

    public Car(String brand, String model, int year, double price,
               String description, int imageResId, String sellerName, String sellerPhone) {
        this(brand, model, year, price, description, imageResId, sellerName, sellerPhone,
                0, "", "");
    }

    public Car(String brand, String model, int year, double price,
               String description, int imageResId, String sellerName, String sellerPhone,
               int mileageKm, String gearbox, String fuel) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.description = description;
        this.imageResId = imageResId;
        this.sellerName = sellerName;
        this.sellerPhone = sellerPhone;
        this.mileageKm = mileageKm;
        this.gearbox = gearbox == null ? "" : gearbox;
        this.fuel = fuel == null ? "" : fuel;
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

    public int getMileageKm() {
        return mileageKm;
    }

    public String getGearbox() {
        return gearbox;
    }

    public String getFuel() {
        return fuel;
    }

    /**
     * Combines brand and model into a single display title (e.g., "Toyota Corolla").
     */
    public String getFullName() {
        return brand + " " + model;
    }

    /**
     * Formats the price with comma separators, without the currency
     * (the currency suffix comes from R.string.price_format).
     */
    public String getFormattedPrice() {
        NumberFormat formatter = NumberFormat.getNumberInstance(Locale.US);
        formatter.setMaximumFractionDigits(0);
        return formatter.format(price);
    }

    /**
     * Formats the mileage with comma separators (e.g. "16,000").
     */
    public String getFormattedMileage() {
        NumberFormat formatter = NumberFormat.getNumberInstance(Locale.US);
        formatter.setMaximumFractionDigits(0);
        return formatter.format(mileageKm);
    }
}
