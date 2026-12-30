package io.github.mibrahimiti.vehicle.domain.services;

import io.github.mibrahimiti.vehicle.domain.exception.InvalidVehicleDataException;
import io.github.mibrahimiti.vehicle.domain.models.Vehicle;
import io.github.mibrahimiti.vehicle.domain.models.VehicleId;
import io.github.mibrahimiti.vehicle.domain.util.Validate;

public class VehicleService {
  // Validate business rule, example: Vehicle must have a make and body type
  public void validate(Vehicle vehicle) {
    Validate.notNull(vehicle, "vehicle");

    if (vehicle.getMake() == null) {
      throw new InvalidVehicleDataException("Vehicle make is required");
    }

    if (vehicle.getBodyType() == null) {
      throw new InvalidVehicleDataException("BodyType cannot be null");
    }
  }

  public void validate(VehicleId vehicleId) {
    Validate.notNull(vehicleId, "VehicleId");
  }
}
