package edu.mce.srinidhi.mobileshop.models;

public class Mobile {
    private long id;
    private String brand;
    private String model;
    private int year_launched;
    private double price;

    public Mobile() {
    }

    public Mobile(long id, String brand, String model, int year_launched, double price) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year_launched = year_launched;
        this.price = price;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear_launched() {
        return year_launched;
    }

    public void setYear_launched(int year_launched) {
        this.year_launched = year_launched;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("%-10d%-15s%-25s%-10d%-15.2f",
                this.id,this.brand,this.model,this.year_launched,this.price);
    }
}
