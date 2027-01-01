package com.rental.service;

import com.rental.model.Vehicle;
import com.rental.util.FileUtil;

import java.util.ArrayList;
import java.util.List;

public class RentalService {

    private List<Vehicle> vehicles = new ArrayList<>();
    private final String FILE_NAME = "vehicles.txt";

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        FileUtil.writeToFile(FILE_NAME, vehicle.toString());
    }

    public void showVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles available.");
            return;
        }

        for (Vehicle v : vehicles) {
            System.out.println(v.getId() + " | " + v.getName() + " | " +
                    v.getType() + " | Rent: " + v.getRentPerDay() +
                    " | Available: " + v.isAvailable());
        }
    }

    public void rentVehicle(int id) {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }

        for (Vehicle v : vehicles) {
            if (v.getId() == id) {
                if (v.isAvailable()) {
                    v.setAvailable(false);
                    System.out.println("Vehicle allotted successfully.");
                } else {
                    System.out.println("Vehicle is already rented.");
                }
                return;
            }
        }

        System.out.println("Vehicle not found.");
    }

    public void returnVehicle(int id) {
        for (Vehicle v : vehicles) {
            if (v.getId() == id) {
                if (!v.isAvailable()) {
                    v.setAvailable(true);
                    System.out.println("Vehicle returned successfully.");
                } else {
                    System.out.println("Vehicle was not rented.");
                }
                return;
            }
        }

        System.out.println("Vehicle not found.");
    }
}
