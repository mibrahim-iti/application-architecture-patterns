package io.github.mibrahimiti.vehicle.ports.out;

import java.util.List;
import java.util.Optional;

import io.github.mibrahimiti.vehicle.domain.model.Vehicle;
import io.github.mibrahimiti.vehicle.domain.model.VehicleId;

public interface VehicleRepositoryQueryPort {
  long count();

  List<Vehicle> findAll(int page, int size);

  Optional<Vehicle> findById(VehicleId id);
}
