package com.project.vms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.vms.model.Vehicle;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle,Integer> {

}
