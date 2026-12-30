package io.github.mibrahimiti.vehicle.domain.service;

import io.github.mibrahimiti.vehicle.domain.exception.VehicleNotFoundException;
import io.github.mibrahimiti.vehicle.domain.model.Vehicle;
import io.github.mibrahimiti.vehicle.domain.model.VehicleId;
import io.github.mibrahimiti.vehicle.domain.util.Validate;
import io.github.mibrahimiti.vehicle.ports.in.VehicleCommandPort;
import io.github.mibrahimiti.vehicle.ports.out.VehicleRepositoryCommandPort;
import io.github.mibrahimiti.vehicle.ports.out.VehicleRepositoryQueryPort;

public class VehicleCommandService implements VehicleCommandPort {
  private final VehicleRepositoryCommandPort vehicleRepositoryCommand;
  private final VehicleRepositoryQueryPort vehicleRepositoryQuery;

  public VehicleCommandService(VehicleRepositoryCommandPort vehicleRepositoryCommand, VehicleRepositoryQueryPort vehicleRepositoryQuery) {
    this.vehicleRepositoryCommand = vehicleRepositoryCommand;
    this.vehicleRepositoryQuery = vehicleRepositoryQuery;
  }

  @Override
  public VehicleId createVehicle(Vehicle vehicle) {
    Validate.notNull(vehicle, "vehicle");

    return vehicleRepositoryCommand.save(vehicle);
  }

  @Override
  public void deleteVehicle(VehicleId vehicleId) {
    Validate.notNull(vehicleId, "VehicleId");

    vehicleRepositoryCommand.delete(vehicleId);
  }

  @Override
  public void updateVehicle(VehicleId vehicleId, Vehicle vehicle) {
    Validate.notNull(vehicleId, "VehicleId");
    Validate.notNull(vehicle, "vehicle");

    Vehicle existingVehicle = vehicleRepositoryQuery.findById(vehicleId)
        .orElseThrow(() -> new VehicleNotFoundException(vehicleId));

    existingVehicle.updateDetails(vehicle.getBodyType(), vehicle.getMake(), vehicle.getModel());
    existingVehicle.setActive(vehicle.isActive());

    vehicleRepositoryCommand.save(existingVehicle);
  }
}
