package io.github.mibrahimiti.vehicle.domain.service;

import java.util.List;
import java.util.Optional;

import io.github.mibrahimiti.vehicle.domain.model.Vehicle;
import io.github.mibrahimiti.vehicle.domain.model.VehicleId;
import io.github.mibrahimiti.vehicle.domain.model.objectvalue.PagedResult;
import io.github.mibrahimiti.vehicle.domain.util.Validate;
import io.github.mibrahimiti.vehicle.ports.in.VehicleQueryPort;
import io.github.mibrahimiti.vehicle.ports.out.VehicleRepositoryQueryPort;

public class VehicleQueryService implements VehicleQueryPort {
  private final VehicleRepositoryQueryPort vehicleRepositoryQuery;

  public VehicleQueryService(VehicleRepositoryQueryPort vehicleRepositoryQuery) {
    this.vehicleRepositoryQuery = vehicleRepositoryQuery;
  }

  @Override
  public Optional<Vehicle> getVehicle(VehicleId vehicleId) {
    Validate.notNull(vehicleId, "VehicleId");

    return vehicleRepositoryQuery.findById(vehicleId);
  }

  @Override
  public PagedResult<Vehicle> listVehicles(int page, int pageSize) {
    Validate.notNegative(page, "Page");
    Validate.isPositive(pageSize, "pageSize");

    List<Vehicle> vehicles = vehicleRepositoryQuery.findAll(page, pageSize);
    long totalCount = vehicleRepositoryQuery.count();

    return new PagedResult<>(vehicles, page, pageSize, totalCount);
  }
}
