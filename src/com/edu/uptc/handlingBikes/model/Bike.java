package com.edu.uptc.handlingBikes.model;

import java.io.Serializable;

public class Bike implements Serializable{
	
	private static final long serialVersionUID = 1L; 

    private String code;
    private String brand;
    private String color;
    private String type;
    private String model;
    private String price;

    public Bike(String code, String brand, String type, String price) {
		super();
		this.code = code;
		this.brand = brand;
		this.type = type;
		this.price = price;
	}

    public Bike(String code, String brand, String color, String type, String model, String price) {
        this.code = code;
        this.brand = brand;
        this.color = color;
        this.type = type;
        this.model = model;
        this.price = price;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }
}