package com.lubiasystem.menuexcepciones.clases;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Passenger {
    protected final StringProperty name = new SimpleStringProperty();

    public StringProperty nameProperty() { return name; }
    public String getName() { return name.get(); }
    public void setName(String valor) { this.name.set(valor); }
}
