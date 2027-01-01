package com.rental.model;

public abstract class Vehicle {
    private int id;
    private String name;
    private double rentPerDay;
    private boolean isAvailable;

    public Vehicle(int id, String name, double rentPerDay) {
        this.id = id;
        this.name = name;
        this.rentPerDay = rentPerDay;
        this.isAvailable = true;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getRentPerDay() { return rentPerDay; }
    public boolean isAvailable() { return isAvailable; }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return id + "," + name + "," + getType() + "," + rentPerDay + "," + isAvailable;
    }
}
