package io.github.mibrahimiti.vehicle.domain.exception;

import io.github.mibrahimiti.vehicle.domain.models.VehicleId;

public class VehicleNotFoundException extends RuntimeException {
  public VehicleNotFoundException(VehicleId vehicleId) {
    super("Vehicle not found: " + vehicleId);
  }
}
