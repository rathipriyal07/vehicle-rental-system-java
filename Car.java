package com.rental.model;

public class Car extends Vehicle {

    public Car(int id, String name, double rentPerDay) {
        super(id, name, rentPerDay);
    }

    @Override
    public String getType() {
        return "Car";
    }
}
