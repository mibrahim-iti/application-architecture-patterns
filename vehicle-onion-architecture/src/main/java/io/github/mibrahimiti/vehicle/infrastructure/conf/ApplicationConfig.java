package io.github.mibrahimiti.vehicle.infrastructure.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import io.github.mibrahimiti.vehicle.application.usecases.CreateVehicleUseCase;
import io.github.mibrahimiti.vehicle.application.usecases.DeleteVehicleUseCase;
import io.github.mibrahimiti.vehicle.application.usecases.FetchPagedVehiclesUseCase;
import io.github.mibrahimiti.vehicle.application.usecases.FetchVehicleByIdUseCase;
import io.github.mibrahimiti.vehicle.application.usecases.UpdateVehicleUseCase;
import io.github.mibrahimiti.vehicle.domain.repositories.VehicleRepository;
import io.github.mibrahimiti.vehicle.domain.services.VehicleService;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "io.github.mibrahimiti.vehicle.infrastructure.persistence")
public class ApplicationConfig {
  @Bean
  CreateVehicleUseCase createVehicleUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    return new CreateVehicleUseCase(vehicleRepository, vehicleService);
  }

  @Bean
  DeleteVehicleUseCase deleteVehicleUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    return new DeleteVehicleUseCase(vehicleRepository, vehicleService);
  }

  @Bean
  FetchPagedVehiclesUseCase fetchPagedVehiclesUseCase(VehicleRepository vehicleRepository) {
    return new FetchPagedVehiclesUseCase(vehicleRepository);
  }

  @Bean
  FetchVehicleByIdUseCase fetchVehicleByIdUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    return new FetchVehicleByIdUseCase(vehicleRepository, vehicleService);
  }

  @Bean
  UpdateVehicleUseCase updateVehicleUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    return new UpdateVehicleUseCase(vehicleRepository, vehicleService);
  }

  @Bean
  VehicleService vehicleService() {
    return new VehicleService();
  }
}
