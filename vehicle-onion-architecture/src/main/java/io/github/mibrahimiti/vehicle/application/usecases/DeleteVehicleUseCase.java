package io.github.mibrahimiti.vehicle.application.usecases;

import io.github.mibrahimiti.vehicle.domain.models.VehicleId;
import io.github.mibrahimiti.vehicle.domain.repositories.VehicleRepository;
import io.github.mibrahimiti.vehicle.domain.services.VehicleService;

public class DeleteVehicleUseCase {
  private final VehicleRepository vehicleRepository;
  private final VehicleService vehicleService;

  public DeleteVehicleUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    this.vehicleRepository = vehicleRepository;
    this.vehicleService = vehicleService;
  }

  public void delete(VehicleId vehicleId) {
    vehicleService.validate(vehicleId);

    vehicleRepository.delete(vehicleId);
  }
}
