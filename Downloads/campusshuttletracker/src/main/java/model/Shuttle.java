package com.example.campusshuttletracker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Shuttle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String routeName;
    private String driverName;
    private String currentLocation;
    private String status; // Running / Stopped

    // Default constructor
    public Shuttle() {}

    // Parameterized constructor
    public Shuttle(String routeName, String driverName, String currentLocation, String status) {
        this.routeName = routeName;
        this.driverName = driverName;
        this.currentLocation = currentLocation;
        this.status = status;
    }

    // Getters and setters
    public Long getId() { return id; }
    public String getRouteName() { return routeName; }
    public void setRouteName(String routeName) { this.routeName = routeName; }
    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }
    public String getCurrentLocation() { return currentLocation; }
    public void setCurrentLocation(String currentLocation) { this.currentLocation = currentLocation; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
