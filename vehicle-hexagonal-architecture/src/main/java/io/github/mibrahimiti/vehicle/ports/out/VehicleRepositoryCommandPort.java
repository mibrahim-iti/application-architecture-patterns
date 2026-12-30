package io.github.mibrahimiti.vehicle.ports.out;

import io.github.mibrahimiti.vehicle.domain.model.Vehicle;
import io.github.mibrahimiti.vehicle.domain.model.VehicleId;

public interface VehicleRepositoryCommandPort {
  void delete(VehicleId id);

  VehicleId save(Vehicle vehicle);
}
