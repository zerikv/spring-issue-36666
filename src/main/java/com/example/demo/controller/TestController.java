package com.example.demo.controller;

import com.example.demo.validation.TestCrossValidation;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
@Validated
public class TestController {

    /**
     * Returns a hard-coded JSON payload.
     * The {@link TestCrossValidation} constraint always fails, so in practice this
     * method body is never reached — the validator intercepts the call first.
     */
    @GetMapping("/tenant/{tenant-id}/products/{product-id}")
    @TestCrossValidation
    public ResponseEntity<Map<String, String>> getProduct(
            @PathVariable("tenant-id") Integer tenantId,
            @PathVariable("product-id") Integer productId) {

        return ResponseEntity.ok(Map.of("result", "OK"));
    }
}
