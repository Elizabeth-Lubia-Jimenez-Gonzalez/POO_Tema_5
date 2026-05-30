package com.lubiasystem.menuexcepciones.clases;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Subject {
    protected final StringProperty name = new SimpleStringProperty();
    protected final IntegerProperty credits = new SimpleIntegerProperty();

    public StringProperty nameProperty() {
        return name;
    }

    public String getName() {
        return name.get();
    }

    public void setName(String valor) {
        this.name.set(valor);
    }

    // Propiedad y Getters/Setters para Credits
    public IntegerProperty creditsProperty() {
        return credits;
    }

    public int getCredits() {
        return credits.get();
    }
    public void setCredits(int valor) {
        this.credits.set(valor);
    }
    public String getState() {
        if (this.getCredits() < 70) {
            return "High Credit";
        }
        return "Normal";
    }
}



