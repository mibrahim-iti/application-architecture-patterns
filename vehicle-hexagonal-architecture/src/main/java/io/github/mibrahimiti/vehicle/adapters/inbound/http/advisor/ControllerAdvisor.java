package io.github.mibrahimiti.vehicle.adapters.inbound.http.advisor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import io.github.mibrahimiti.vehicle.domain.exception.InvalidVehicleDataException;
import io.github.mibrahimiti.vehicle.domain.exception.VehicleNotFoundException;

/**
 * Turns exceptions into answers. The parent class answers the errors of Spring itself, such as a request that is not valid.
 */
@RestControllerAdvice
public class ControllerAdvisor extends ResponseEntityExceptionHandler {
  private static final Logger LOGGER = LoggerFactory.getLogger(ControllerAdvisor.class);

  @ExceptionHandler(Exception.class)
  public ProblemDetail handleGeneral(Exception exception) {
    LOGGER.error("Unexpected error", exception);
    return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred");
  }

  @ExceptionHandler({IllegalArgumentException.class, InvalidVehicleDataException.class})
  public ProblemDetail handleInvalidData(RuntimeException exception) {
    return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getMessage());
  }

  @ExceptionHandler(VehicleNotFoundException.class)
  public ProblemDetail handleVehicleNotFound(VehicleNotFoundException exception) {
    return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
  }
}
