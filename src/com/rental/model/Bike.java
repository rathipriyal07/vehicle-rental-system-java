package com.rental.model;

public class Bike extends Vehicle {

    public Bike(int id, String name, double rentPerDay) {
        super(id, name, rentPerDay);
    }


    @Override
    public String getType() {
        return "Bike";
    }
}
