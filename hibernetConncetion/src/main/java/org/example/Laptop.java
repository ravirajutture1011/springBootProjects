package org.example;

//import jakarta.persistence.Embeddable;

//@Embeddable  -- was for putting laptop data in single row, now using seperate tables and exploring mappings

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Laptop {
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "lid=" + lid +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", price=" + price +
                '}';
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
    @Id
    private  int lid;
    private String brand;

    public int getLid() {
        return lid;
    }

    public void setLid(int lid) {
        this.lid = lid;
    }

    private String model;
    private  int price;

}
