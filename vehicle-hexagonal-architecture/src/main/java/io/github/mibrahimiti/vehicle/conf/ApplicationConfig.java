package io.github.mibrahimiti.vehicle.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import io.github.mibrahimiti.vehicle.domain.service.VehicleActivationService;
import io.github.mibrahimiti.vehicle.domain.service.VehicleCommandService;
import io.github.mibrahimiti.vehicle.domain.service.VehicleQueryService;
import io.github.mibrahimiti.vehicle.ports.in.VehicleActivationPort;
import io.github.mibrahimiti.vehicle.ports.in.VehicleCommandPort;
import io.github.mibrahimiti.vehicle.ports.in.VehicleQueryPort;
import io.github.mibrahimiti.vehicle.ports.out.VehicleRepositoryCommandPort;
import io.github.mibrahimiti.vehicle.ports.out.VehicleRepositoryQueryPort;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "io.github.mibrahimiti.vehicle.adapters.outbound.persistence")
public class ApplicationConfig {
  @Bean
  VehicleActivationPort vehicleActivationPort(VehicleRepositoryCommandPort vehicleRepositoryCommand, VehicleRepositoryQueryPort vehicleRepositoryQuery) {
    return new VehicleActivationService(vehicleRepositoryCommand, vehicleRepositoryQuery);
  }

  @Bean
  VehicleCommandPort vehicleCommandPort(VehicleRepositoryCommandPort vehicleRepositoryCommand, VehicleRepositoryQueryPort vehicleRepositoryQuery) {
    return new VehicleCommandService(vehicleRepositoryCommand, vehicleRepositoryQuery);
  }

  @Bean
  VehicleQueryPort vehicleQueryPort(VehicleRepositoryQueryPort vehicleRepositoryQuery) {
    return new VehicleQueryService(vehicleRepositoryQuery);
  }
}
