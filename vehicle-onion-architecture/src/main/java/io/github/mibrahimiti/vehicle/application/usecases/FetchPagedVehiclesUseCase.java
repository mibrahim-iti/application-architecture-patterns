package io.github.mibrahimiti.vehicle.application.usecases;

import java.util.List;

import io.github.mibrahimiti.vehicle.application.dtos.response.PagedVehicleResponse;
import io.github.mibrahimiti.vehicle.application.mappers.ResponseMapper;
import io.github.mibrahimiti.vehicle.domain.models.Vehicle;
import io.github.mibrahimiti.vehicle.domain.models.objectvalue.PagedResult;
import io.github.mibrahimiti.vehicle.domain.repositories.VehicleRepository;
import io.github.mibrahimiti.vehicle.domain.util.Validate;

public class FetchPagedVehiclesUseCase {
  private final VehicleRepository vehicleRepository;

  public FetchPagedVehiclesUseCase(VehicleRepository vehicleRepository) {
    this.vehicleRepository = vehicleRepository;
  }

  public PagedVehicleResponse fetch(int page, int pageSize) {
    Validate.notNegative(page, "Page");
    Validate.isPositive(pageSize, "pageSize");

    List<Vehicle> vehicles = vehicleRepository.findAll(page, pageSize);
    long totalCount = vehicleRepository.count();

    return ResponseMapper.toPagedVehicleResponse(new PagedResult<>(vehicles, page, pageSize, totalCount));
  }
}
