package com.project.vms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.vms.model.Vehicle;
import com.project.vms.repository.VehicleRepository;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public void saveVehicle(Vehicle vehicle) {
        System.out.println("In Service Layer: " + vehicle);
        vehicleRepository.save(vehicle);
    }

    @Override
    public List<Vehicle> getVehicles() {
        return vehicleRepository.findAll();
    }

	@Override
	public void deleteVehicle(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Vehicle getVehicle(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

    
}
