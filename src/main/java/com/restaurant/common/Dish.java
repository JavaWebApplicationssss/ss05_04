package com.restaurant.common;

public class Dish {
    private Long id;
    private String name;
    private Double price;
    private boolean isAvailable;

    public Dish() {
    }

    public Dish(Long id, String name, Double price, boolean isAvailable) {
        this.id = id;
        this.price = price;
        this.name = name;
        this.isAvailable = isAvailable;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public Long getId() {
        return id;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
