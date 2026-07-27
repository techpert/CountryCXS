package com.example.countrycxs.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.countrycxs.dto.fast.request.UpdateFeatureRequest;
import com.example.countrycxs.dto.fast.response.FeatureResponse;
import com.example.countrycxs.processor.FeatureProcessor;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/features")
@Tag(name = "Feature API", description = "Feature Flag APIs")
public class FeatureController {

    private final FeatureProcessor featureProcessor;

    @Operation(summary = "Get all features")
    @GetMapping
    public List<FeatureResponse> getAll() {

        return featureProcessor.getAll();
    }

    @Operation(summary = "Get feature")
    @GetMapping("/{name}")
    public FeatureResponse get(
            @PathVariable String name) {

        return featureProcessor.get(name);
    }

    @Operation(summary = "Update feature")
    @PutMapping("/{name}")
    public FeatureResponse update(
            @PathVariable String name,
            @Valid @RequestBody UpdateFeatureRequest request) {

        return featureProcessor.update(name, request);
    }

}