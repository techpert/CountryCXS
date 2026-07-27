package com.example.countrycxs.service;

import java.util.List;

import com.example.countrycxs.dto.fast.request.FastCreateCountryRequest;
import com.example.countrycxs.dto.fast.request.FastUpdateCountryRequest;
import com.example.countrycxs.dto.fast.response.FastCountryResponse;

public interface CountryService {

    List<FastCountryResponse> getAll();

    FastCountryResponse get(String code);

    FastCountryResponse create(FastCreateCountryRequest request);

    FastCountryResponse update(String code, FastUpdateCountryRequest request);

    FastCountryResponse patch(String code, Boolean active);

    void delete(String code);
}