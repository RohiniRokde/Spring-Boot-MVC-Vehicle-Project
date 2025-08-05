package com.project.vms.service;

import java.util.List;

import com.project.vms.model.Vehicle;

public interface VehicleService {

    void saveVehicle(Vehicle vehicle);

    List<Vehicle> getVehicles();

    void deleteVehicle(Long id);

    Vehicle getVehicle(Long id);
}
