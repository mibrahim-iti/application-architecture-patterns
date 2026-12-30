package io.github.mibrahimiti.vehicle.adapters.inbound.http.controller;

import java.net.URI;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.github.mibrahimiti.vehicle.adapters.inbound.http.dto.request.CreateVehicleRequest;
import io.github.mibrahimiti.vehicle.adapters.inbound.http.dto.request.UpdateVehicleRequest;
import io.github.mibrahimiti.vehicle.adapters.inbound.http.dto.response.PagedVehicleResponse;
import io.github.mibrahimiti.vehicle.adapters.inbound.http.dto.response.VehicleInfoResponse;
import io.github.mibrahimiti.vehicle.adapters.inbound.http.mapper.ResponseMapper;
import io.github.mibrahimiti.vehicle.domain.model.Vehicle;
import io.github.mibrahimiti.vehicle.domain.model.VehicleId;
import io.github.mibrahimiti.vehicle.domain.model.objectvalue.PagedResult;
import io.github.mibrahimiti.vehicle.ports.in.VehicleCommandPort;
import io.github.mibrahimiti.vehicle.ports.in.VehicleQueryPort;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
  private final VehicleCommandPort vehicleCommandPort;
  private final VehicleQueryPort vehicleQueryPort;

  public VehicleController(VehicleCommandPort vehicleCommandPort, VehicleQueryPort vehicleQueryPort) {
    this.vehicleCommandPort = vehicleCommandPort;
    this.vehicleQueryPort = vehicleQueryPort;
  }

  @PostMapping
  public ResponseEntity<String> create(@Validated @RequestBody CreateVehicleRequest createVehicleRequest) {
    Vehicle vehicle = createVehicleRequest.toDomain();
    VehicleId vehicleId = vehicleCommandPort.createVehicle(vehicle);

    return ResponseEntity.created(URI.create("/api/vehicles/" + vehicleId)).body(vehicleId.toString());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable String id) {
    vehicleCommandPort.deleteVehicle(VehicleId.of(id));

    return ResponseEntity.noContent().build();
  }

  @GetMapping("/{id}")
  public ResponseEntity<VehicleInfoResponse> get(@PathVariable String id) {
    return vehicleQueryPort.getVehicle(VehicleId.of(id))
        .map(vehicle -> ResponseEntity.ok(ResponseMapper.toVehicleResponse(vehicle)))
        .orElse(ResponseEntity.notFound().build());
  }

  @GetMapping
  public ResponseEntity<PagedVehicleResponse> list(@RequestParam(name = "page", defaultValue = "0") @Min(0) int page,
      @RequestParam(name = "pageSize", defaultValue = "10") @Min(1) @Max(100) int pageSize) {

    PagedResult<Vehicle> pagedResult = vehicleQueryPort.listVehicles(page, pageSize);
    return ResponseEntity.ok(ResponseMapper.toPagedVehicleResponse(pagedResult));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Void> update(@PathVariable String id, @Validated @RequestBody UpdateVehicleRequest updateVehicleRequest) {
    Vehicle vehicle = updateVehicleRequest.toDomain();
    vehicleCommandPort.updateVehicle(VehicleId.of(id), vehicle);

    return ResponseEntity.noContent().build();
  }
}
