package com.lubiasystem.menuexcepciones.clases;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Person {
    protected final StringProperty name = new SimpleStringProperty();
    protected final IntegerProperty age = new SimpleIntegerProperty();

    public StringProperty nameProperty() {
        return name;
    }

    public String getName() {
        return name.get();
    }

    public void setName(String valor) {
        this.name.set(valor);
    }
    public IntegerProperty ageProperty() {
        return age;
    }

    public int getAge() {
        return age.get();
    }

    public void setAge(int valor) {
        this.age.set(valor);
    }

    public String getState() {
        if (this.getAge() > 17) {
            return "Adult";
        }
        return "Underage";
    }
}

