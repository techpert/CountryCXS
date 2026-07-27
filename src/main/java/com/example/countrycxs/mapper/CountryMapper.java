package com.example.countrycxs.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.countrycxs.dto.fast.request.FastCreateCountryRequest;
import com.example.countrycxs.dto.fast.request.FastPatchCountryRequest;
import com.example.countrycxs.dto.fast.request.FastUpdateCountryRequest;
import com.example.countrycxs.dto.fast.response.FastCountryResponse;
import com.example.countrycxs.dto.request.CreateCountryRequest;
import com.example.countrycxs.dto.request.PatchCountryRequest;
import com.example.countrycxs.dto.request.UpdateCountryRequest;
import com.example.countrycxs.dto.response.CountryResponse;

@Component
public class CountryMapper {

    public FastCreateCountryRequest toFast(CreateCountryRequest request) {

        FastCreateCountryRequest fastRequest = new FastCreateCountryRequest();

        fastRequest.setCountryCode(request.getCode());
        fastRequest.setCountryName(request.getName());
        fastRequest.setCurrencyCode(request.getCurrency());

        return fastRequest;
    }

    public FastUpdateCountryRequest toFast(UpdateCountryRequest request) {

        FastUpdateCountryRequest fastRequest = new FastUpdateCountryRequest();

        fastRequest.setCountryCode(request.getCountryCode());
        fastRequest.setCountryName(request.getCountryName());
        fastRequest.setCurrencyCode(request.getCurrencyCode());

        return fastRequest;
    }

    public FastPatchCountryRequest toFast(PatchCountryRequest request) {

        FastPatchCountryRequest fastRequest = new FastPatchCountryRequest();

        fastRequest.setActive(request.getEnabled());

        return fastRequest;
    }

    public CountryResponse toClient(FastCountryResponse response) {

        CountryResponse countryResponse = new CountryResponse();

        countryResponse.setCode(response.getCountryCode());
        countryResponse.setName(response.getCountryName());
        countryResponse.setCurrency(response.getCurrencyCode());
        countryResponse.setEnabled(response.getActive());

        return countryResponse;
    }

    public List<CountryResponse> toClient(List<FastCountryResponse> responses) {

        return responses.stream()
                .map(this::toClient)
                .toList();
    }

}