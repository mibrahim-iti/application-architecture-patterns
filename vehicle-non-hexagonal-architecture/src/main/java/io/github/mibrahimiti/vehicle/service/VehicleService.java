package io.github.mibrahimiti.vehicle.service;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import io.github.mibrahimiti.vehicle.model.domain.Vehicle;
import io.github.mibrahimiti.vehicle.model.domain.VehicleId;
import io.github.mibrahimiti.vehicle.model.dto.PersistedVehicle;
import io.github.mibrahimiti.vehicle.model.dto.VehicleInfo;
import io.github.mibrahimiti.vehicle.repository.VehicleRepository;
import io.github.mibrahimiti.vehicle.util.Validate;

@Service
public class VehicleService {
  private static final String VEHICLE_ID = "vehicleId";

  private final VehicleRepository vehicleRepository;

  public VehicleService(VehicleRepository vehicleRepository) {
    this.vehicleRepository = vehicleRepository;
  }

  public String createVehicle(VehicleInfo vehicleInfo) {
    Validate.notNull(vehicleInfo, "vehicleDto");

    return vehicleRepository.save(vehicleInfo.toVehicle()).getId();
  }

  public void deleteVehicle(VehicleId vehicleId) {
    Validate.notNull(vehicleId, VEHICLE_ID);

    vehicleRepository.deleteById(vehicleId.toString());
  }

  public Optional<VehicleInfo> getVehicle(VehicleId vehicleId) {
    Validate.notNull(vehicleId, VEHICLE_ID);

    return vehicleRepository.findById(vehicleId.toString())
        .map(vehicle -> vehicle.toVehicleData().vehicleInfo());
  }

  public List<PersistedVehicle> listVehicles(int page, int pageSize) {
    Pageable pageable = Pageable.ofSize(pageSize).withPage(page);

    return vehicleRepository.findAll(pageable).stream().map(Vehicle::toVehicleData).toList();
  }

  public void updateVehicle(VehicleId vehicleId, VehicleInfo vehicleInfo) {
    Validate.notNull(vehicleId, VEHICLE_ID);
    Validate.notNull(vehicleInfo, "vehicleDto");

    Vehicle vehicle = vehicleRepository.findById(vehicleId.toString())
        .orElseThrow(() -> new EntityNotFoundException("Vehicle not found: " + vehicleId));
    vehicle.updateDetails(vehicleInfo.bodyType(), vehicleInfo.make(), vehicleInfo.model());
    vehicle.setActive(vehicleInfo.active());

    vehicleRepository.save(vehicle);
  }
}
