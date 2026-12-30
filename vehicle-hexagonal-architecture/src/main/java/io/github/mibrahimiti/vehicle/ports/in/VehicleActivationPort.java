package io.github.mibrahimiti.vehicle.ports.in;

import io.github.mibrahimiti.vehicle.domain.model.VehicleId;

public interface VehicleActivationPort {
  void activateVehicle(VehicleId vehicleId);

  void deactivateVehicle(VehicleId vehicleId);
}
