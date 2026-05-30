package com.lubiasystem.menuexcepciones.clases;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Ticket {
    protected final StringProperty type = new SimpleStringProperty();
    protected final DoubleProperty price = new SimpleDoubleProperty();

    public StringProperty typeProperty() {
        return type;
    }

    public String getType() {
        return type.get();
    }
    public void setType(String valor) {
        this.type.set(valor);
    }

    public DoubleProperty priceProperty() {
        return price;
    }

    public double getPrice() {
        return price.get();
    }

    public void setPrice(double valor) {
        this.price.set(valor);
    }
    public String getState() {
        if (this.getPrice() > 150.0) {
            return "VIP Tier";
        }
        return "General Tier";
    }
}


