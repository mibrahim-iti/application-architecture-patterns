package io.github.mibrahimiti.vehicle.ports.in;

import java.util.Optional;

import io.github.mibrahimiti.vehicle.domain.model.Vehicle;
import io.github.mibrahimiti.vehicle.domain.model.VehicleId;
import io.github.mibrahimiti.vehicle.domain.model.objectvalue.PagedResult;

public interface VehicleQueryPort {
  Optional<Vehicle> getVehicle(VehicleId vehicleId);

  PagedResult<Vehicle> listVehicles(int page, int pageSize);
}
