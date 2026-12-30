package io.github.mibrahimiti.vehicle;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * The three projects have the same tests, because a caller must not see which style is behind the API.
 */
@SpringBootTest
@AutoConfigureMockMvc
class VehicleApiTest {
  private static final String VEHICLES = "/api/vehicles";
  private static final String VEHICLE = VEHICLES + "/{id}";
  private static final String UNKNOWN_ID = "00000000-0000-0000-0000-000000000000";

  @Autowired
  private MockMvc mockMvc;

  private static String vehicle(String chassis, String make, boolean active) {
    return """
        {"chassis": "%s", "make": "%s", "model": 2020, "bodyType": "VAN", "active": %s}
        """.formatted(chassis, make, active);
  }

  @Test
  void shouldAnswerBadRequestForAnInvalidId() throws Exception {
    mockMvc.perform(get(VEHICLE, "not-an-id")).andExpect(status().isBadRequest());
  }

  @Test
  void shouldAnswerNotFoundForAnUnknownVehicle() throws Exception {
    mockMvc.perform(get(VEHICLE, UNKNOWN_ID)).andExpect(status().isNotFound());
    mockMvc.perform(put(VEHICLE, UNKNOWN_ID).contentType(MediaType.APPLICATION_JSON).content(vehicle("TESTCHASSS0000001", "Audi", true)))
        .andExpect(status().isNotFound());
  }

  @Test
  void shouldCreateAndReadAVehicle() throws Exception {
    String id = create(vehicle("TESTCHASSS0000002", "Audi", true));

    mockMvc.perform(get(VEHICLE, id))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.chassis").value("TESTCHASSS0000002"))
        .andExpect(jsonPath("$.make").value("Audi"))
        .andExpect(jsonPath("$.model").value(2020))
        .andExpect(jsonPath("$.active").value(true));
  }

  @Test
  void shouldDeleteAVehicle() throws Exception {
    String id = create(vehicle("TESTCHASSS0000003", "Audi", true));

    mockMvc.perform(delete(VEHICLE, id)).andExpect(status().isNoContent());

    mockMvc.perform(get(VEHICLE, id)).andExpect(status().isNotFound());
  }

  @Test
  void shouldListVehicles() throws Exception {
    String id = create(vehicle("TESTCHASSS0000004", "Audi", true));

    mockMvc.perform(get(VEHICLES).param("pageSize", "100"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.content[*].id").value(hasItem(id)));
  }

  @Test
  void shouldRefuseAnInvalidChassis() throws Exception {
    mockMvc.perform(post(VEHICLES).contentType(MediaType.APPLICATION_JSON).content(vehicle("TOO-SHORT", "Audi", true))).andExpect(status().isBadRequest());
  }

  @Test
  void shouldUpdateAVehicle() throws Exception {
    String id = create(vehicle("TESTCHASSS0000005", "Audi", true));

    mockMvc.perform(put(VEHICLE, id).contentType(MediaType.APPLICATION_JSON).content(vehicle("TESTCHASSS0000005", "Seat", false)))
        .andExpect(status().isNoContent());

    mockMvc.perform(get(VEHICLE, id))
        .andExpect(jsonPath("$.make").value("Seat"))
        .andExpect(jsonPath("$.active").value(false));
  }

  private String create(String vehicle) throws Exception {
    return mockMvc.perform(post(VEHICLES).contentType(MediaType.APPLICATION_JSON).content(vehicle))
        .andExpect(status().isCreated())
        .andReturn().getResponse().getContentAsString();
  }
}
