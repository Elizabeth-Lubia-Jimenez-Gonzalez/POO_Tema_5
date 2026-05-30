package com.lubiasystem.menuexcepciones.clases;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Item {
    protected final StringProperty name = new SimpleStringProperty();
    protected final DoubleProperty price = new SimpleDoubleProperty();

    public StringProperty nameProperty() {
        return name;
    }

    public String getName() {
        return name.get();
    }

    public void setName(String valor) {
        this.name.set(valor);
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
        if (this.getPrice() > 100.0) {
            return "Expensive";
        }
        return "Affordable";
    }
}


