package io.github.mibrahimiti.vehicle.domain.service;

import io.github.mibrahimiti.vehicle.domain.exception.VehicleNotFoundException;
import io.github.mibrahimiti.vehicle.domain.model.Vehicle;
import io.github.mibrahimiti.vehicle.domain.model.VehicleId;
import io.github.mibrahimiti.vehicle.domain.util.Validate;
import io.github.mibrahimiti.vehicle.ports.in.VehicleActivationPort;
import io.github.mibrahimiti.vehicle.ports.out.VehicleRepositoryCommandPort;
import io.github.mibrahimiti.vehicle.ports.out.VehicleRepositoryQueryPort;

public class VehicleActivationService implements VehicleActivationPort {
  private final VehicleRepositoryCommandPort vehicleRepositoryCommand;
  private final VehicleRepositoryQueryPort vehicleRepositoryQuery;

  public VehicleActivationService(VehicleRepositoryCommandPort vehicleRepositoryCommand, VehicleRepositoryQueryPort vehicleRepositoryQuery) {
    this.vehicleRepositoryCommand = vehicleRepositoryCommand;
    this.vehicleRepositoryQuery = vehicleRepositoryQuery;
  }

  @Override
  public void activateVehicle(VehicleId vehicleId) {
    Validate.notNull(vehicleId, "VehicleId");
    
    Vehicle vehicle = vehicleRepositoryQuery.findById(vehicleId)
        .orElseThrow(() -> new VehicleNotFoundException(vehicleId));

    vehicle.activate();
    vehicleRepositoryCommand.save(vehicle);
  }

  @Override
  public void deactivateVehicle(VehicleId vehicleId) {
    Validate.notNull(vehicleId, "VehicleId");

    Vehicle vehicle = vehicleRepositoryQuery.findById(vehicleId)
        .orElseThrow(() -> new VehicleNotFoundException(vehicleId));

    vehicle.deactivate();
    vehicleRepositoryCommand.save(vehicle);
  }
}
