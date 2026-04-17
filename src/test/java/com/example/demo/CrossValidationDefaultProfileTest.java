package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Profile: cvdefault — adapt-constraint-violations=false
 *
 * With this setting, the ConstraintViolationException thrown by the cross-parameter validator
 * propagates as-is and Spring MVC resolves it to HTTP 400 Bad Request.
 *
 * Expected result: this test PASSES.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("cvdefault")
class CrossValidationDefaultProfileTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getProduct_crossParameterViolation_returns400() throws Exception {
        mockMvc.perform(get("/api/tenant/1/products/2"))
               .andExpect(status().isBadRequest());
    }
}
