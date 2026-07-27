package com.example.countrycxs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.countrycxs.constants.ApiConstants;
import com.example.countrycxs.dto.request.CreateCountryRequest;
import com.example.countrycxs.dto.request.PatchCountryRequest;
import com.example.countrycxs.dto.request.UpdateCountryRequest;
import com.example.countrycxs.dto.response.CountryResponse;
import com.example.countrycxs.processor.CountryProcessor;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping(ApiConstants.API_BASE + ApiConstants.COUNTRIES)
@RequiredArgsConstructor
public class CountryController {

    private final CountryProcessor countryProcessor;

    @Operation(summary = "Get all countries")
    @GetMapping
    public List<CountryResponse> getAll() {
        return countryProcessor.getAll();
    }
    
    @GetMapping("/{code}")
    public CountryResponse get(@PathVariable String code) {

        return countryProcessor.get(code);
    }

    @Operation(summary = "Create Country")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CountryResponse create(
            @Valid @RequestBody CreateCountryRequest request) {

        return countryProcessor.create(request);
    }

    @PutMapping("/{code}")
    public CountryResponse update(
            @PathVariable String code,
            @Valid @RequestBody UpdateCountryRequest request) {

        return countryProcessor.update(code, request);
    }

    @PatchMapping("/{code}")
    public CountryResponse patch(
            @PathVariable String code,
            @Valid @RequestBody PatchCountryRequest request) {

        return countryProcessor.patch(code, request);
    }

    @DeleteMapping("/{code}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String code) {

        countryProcessor.delete(code);
    }
}