package com.example.listcountryapp;

public class Country {
    private final String name;
    private final double area;
    public Country(String name, double area) {
        this.name = name;
        this.area = area;
    }
    public String getName() {
        return name;
    }

    public double getArea() {
        return area;
    }
}
