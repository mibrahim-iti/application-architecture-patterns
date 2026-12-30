package io.github.mibrahimiti.vehicle.domain.repositories;


import java.util.List;
import java.util.Optional;

import io.github.mibrahimiti.vehicle.domain.models.Vehicle;
import io.github.mibrahimiti.vehicle.domain.models.VehicleId;

public interface VehicleRepository {
  long count();

  void delete(VehicleId id);

  VehicleId save(Vehicle vehicle);

  List<Vehicle> findAll(int page, int pageSize);

  Optional<Vehicle> findById(VehicleId vehicleId);
}
