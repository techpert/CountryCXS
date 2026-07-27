package com.example.countrycxs.processor;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.countrycxs.dto.fast.request.FastCreateCountryRequest;
import com.example.countrycxs.dto.fast.request.FastUpdateCountryRequest;
import com.example.countrycxs.dto.fast.response.FastCountryResponse;
import com.example.countrycxs.dto.request.CreateCountryRequest;
import com.example.countrycxs.dto.request.PatchCountryRequest;
import com.example.countrycxs.dto.request.UpdateCountryRequest;
import com.example.countrycxs.dto.response.CountryResponse;
import com.example.countrycxs.mapper.CountryMapper;
import com.example.countrycxs.service.CountryService;
import com.example.countrycxs.validator.CountryValidator;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CountryProcessor {

    private final CountryService countryService;
    private final CountryMapper countryMapper;
    private final CountryValidator countryValidator;

    public List<CountryResponse> getAll() {

        List<FastCountryResponse> response = countryService.getAll();

        return countryMapper.toClient(response);
    }

    public CountryResponse get(String code) {

        countryValidator.validateCountryCode(code);

        FastCountryResponse response = countryService.get(code);

        return countryMapper.toClient(response);
    }

    public CountryResponse create(CreateCountryRequest request) {

        countryValidator.validateCreate(request);

        FastCreateCountryRequest fastRequest =
                countryMapper.toFast(request);

        FastCountryResponse response =
                countryService.create(fastRequest);

        return countryMapper.toClient(response);
    }

    public CountryResponse update(String code,
                                  UpdateCountryRequest request) {

        countryValidator.validateUpdate(code, request);

        FastUpdateCountryRequest fastRequest =
                countryMapper.toFast(request);

        FastCountryResponse response =
                countryService.update(code, fastRequest);

        return countryMapper.toClient(response);
    }

    public CountryResponse patch(String code,
                                 PatchCountryRequest request) {

        countryValidator.validatePatch(code, request);

        FastCountryResponse response =
                countryService.patch(code, request.getEnabled());

        return countryMapper.toClient(response);
    }

    public void delete(String code) {

        countryValidator.validateDelete(code);

        countryService.delete(code);
    }

}