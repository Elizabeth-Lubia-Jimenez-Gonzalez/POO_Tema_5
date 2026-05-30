package com.lubiasystem.menuexcepciones.clases;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Baggage extends Passenger {
    private final DoubleProperty weight = new SimpleDoubleProperty();
    private final StringProperty State = new SimpleStringProperty();

    public DoubleProperty pesoProperty() { return weight; }
    public double getPeso() { return weight.get(); }
    public void setPeso(double valor) {
        this.weight.set(valor);

        if (valor > 23.0) {
            this.State.set("Overweight (Charge Applies)");
        } else {
            this.State.set("Permitted");
        }
    }
    public StringProperty estadoProperty() { return State; }
    public String getEstado() { return State.get(); }
}
