package com.lubiasystem.menuexcepciones.clases;

public class Booking extends Ticket {
    private String type;
    private double price;

    @Override
    public String getState() {
        if (this.getPrice() > 300.0) {
            return "Premium Booking";
        }
        return "Standard Booking";
    }
}

