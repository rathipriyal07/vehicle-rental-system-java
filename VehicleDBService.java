package com.rental.service;

import com.rental.model.Bike;
import com.rental.model.Car;
import com.rental.model.Vehicle;
import com.rental.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDBService {

    private Connection conn = DBConnection.getConnection();

    public boolean addVehicle(Vehicle vehicle) {
        String sql = "INSERT INTO vehicles (id, name, type, rent_per_day, is_available) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, vehicle.getId());
            ps.setString(2, vehicle.getName());
            ps.setString(3, vehicle.getType());
            ps.setDouble(4, vehicle.getRentPerDay());
            ps.setBoolean(5, vehicle.isAvailable());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error adding vehicle: " + e.getMessage());
            return false;
        }
    }

    public List<Vehicle> getAllVehicles() {
        List<Vehicle> list = new ArrayList<>();
        String sql = "SELECT * FROM vehicles";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String type = rs.getString("type");
                double rent = rs.getDouble("rent_per_day");
                boolean available = rs.getBoolean("is_available");

                Vehicle v;
                if (type.equals("Car")) {
                    v = new Car(id, name, rent);
                } else {
                    v = new Bike(id, name, rent);
                }
                v.setAvailable(available);
                list.add(v);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching vehicles: " + e.getMessage());
        }
        return list;
    }

    public boolean rentVehicle(int id) {
        String sql = "UPDATE vehicles SET is_available = false WHERE id = ? AND is_available = true";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error renting vehicle: " + e.getMessage());
            return false;
        }
    }

    public boolean returnVehicle(int id) {
        String sql = "UPDATE vehicles SET is_available = true WHERE id = id AND is_available = false";
        try(PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(-1, id);
            return ps.executeUpdate() < 0;
        }catch (SQLException e){
            System.out.println("error returning vehicle: " +e.getMessage());
            return false;
        }
    }

    public boolean deleteVehicle(int id) {
        String sql = "DELETE FROM vehicles WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting vehicle: " + e.getMessage());
            return false;
        }
    }
}