package com.lubiasystem.menuexcepciones.clases;

public class Product extends Item {
    private String name;
    private double price;

    @Override
    public String getState() {
        if (this.getPrice() > 500.0) {
            return "Premium Product";
        }
        return "Standard Product";
    }
}

