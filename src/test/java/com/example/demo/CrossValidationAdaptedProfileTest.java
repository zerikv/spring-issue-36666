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
 * Profile: cvadapted — adapt-constraint-violations=true
 *
 * With this setting, Spring attempts to adapt the ConstraintViolationException raised by the
 * cross-parameter validator into a MethodArgumentNotValidException. However, the adaptation
 * does not handle cross-parameter constraints correctly and the response is NOT HTTP 400.
 *
 * Expected result: this test FAILS — demonstrating the bug.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("cvadapted")
class CrossValidationAdaptedProfileTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getProduct_crossParameterViolation_returns400() throws Exception {
        mockMvc.perform(get("/api/tenant/1/products/2"))
               .andExpect(status().isBadRequest());
    }
}
