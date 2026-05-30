package com.lubiasystem.menuexcepciones.clases;

public class Student extends Person {
    private String name;
    private int age;

    @Override
    public String getState() {
        if (this.getAge() > 60) {
            return "Senior Student";
        }
        return "Regular Student";
    }
}

