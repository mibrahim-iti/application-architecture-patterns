package io.github.mibrahimiti.vehicle.application.usecases;

import io.github.mibrahimiti.vehicle.application.dtos.response.VehicleInfoResponse;
import io.github.mibrahimiti.vehicle.application.mappers.ResponseMapper;
import io.github.mibrahimiti.vehicle.domain.exception.VehicleNotFoundException;
import io.github.mibrahimiti.vehicle.domain.models.VehicleId;
import io.github.mibrahimiti.vehicle.domain.repositories.VehicleRepository;
import io.github.mibrahimiti.vehicle.domain.services.VehicleService;

public class FetchVehicleByIdUseCase {
  private final VehicleRepository vehicleRepository;
  private final VehicleService vehicleService;

  public FetchVehicleByIdUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    this.vehicleRepository = vehicleRepository;
    this.vehicleService = vehicleService;
  }

  public VehicleInfoResponse fetch(VehicleId vehicleId) {
    vehicleService.validate(vehicleId);

    return vehicleRepository.findById(vehicleId)
        .map(ResponseMapper::toVehicleResponse)
        .orElseThrow(() -> new VehicleNotFoundException(vehicleId));
  }
}
