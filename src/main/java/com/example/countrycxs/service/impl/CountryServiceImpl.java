package com.example.countrycxs.service.impl;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.countrycxs.dto.fast.request.FastCreateCountryRequest;
import com.example.countrycxs.dto.fast.request.FastPatchCountryRequest;
import com.example.countrycxs.dto.fast.request.FastUpdateCountryRequest;
import com.example.countrycxs.dto.fast.response.FastCountryResponse;
import com.example.countrycxs.service.CountryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {

    private final RestClient restClient;

    @Override
    public List<FastCountryResponse> getAll() {

        return restClient.get()
                .uri("/api/v1/countries")
                .retrieve()
                .body(new ParameterizedTypeReference<List<FastCountryResponse>>() {});
    }

    @Override
    public FastCountryResponse get(String code) {

        return restClient.get()
                .uri("/api/v1/countries/{code}", code)
                .retrieve()
                .body(FastCountryResponse.class);
    }

    @Override
    public FastCountryResponse create(FastCreateCountryRequest request) {

        return restClient.post()
                .uri("/api/v1/countries")
                .body(request)
                .retrieve()
                .body(FastCountryResponse.class);
    }

    @Override
    public FastCountryResponse update(String code,
                                      FastUpdateCountryRequest request) {

        return restClient.put()
                .uri("/api/v1/countries/{code}", code)
                .body(request)
                .retrieve()
                .body(FastCountryResponse.class);
    }

    @Override
    public FastCountryResponse patch(String code, Boolean active) {

        FastPatchCountryRequest request = new FastPatchCountryRequest();
        request.setActive(active);

        return restClient.patch()
                .uri("/api/v1/countries/{code}", code)
                .body(request)
                .retrieve()
                .body(FastCountryResponse.class);
    }

    @Override
    public void delete(String code) {

        restClient.delete()
                .uri("/api/v1/countries/{code}", code)
                .retrieve()
                .toBodilessEntity();
    }

}