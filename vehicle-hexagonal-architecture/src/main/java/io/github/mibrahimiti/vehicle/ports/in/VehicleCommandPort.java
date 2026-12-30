package io.github.mibrahimiti.vehicle.ports.in;

import io.github.mibrahimiti.vehicle.domain.model.Vehicle;
import io.github.mibrahimiti.vehicle.domain.model.VehicleId;

public interface VehicleCommandPort {
  VehicleId createVehicle(Vehicle vehicle);

  void deleteVehicle(VehicleId vehicleId);

  void updateVehicle(VehicleId vehicleId, Vehicle vehicle);
}
