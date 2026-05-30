package com.lubiasystem.menuexcepciones.clases;

public class Course {
    private String name;
    private int credits;

    public String getState() {
        if (this.credits < 70) {
            return "High Credit";
        }
        return "Normal";
    }
}



