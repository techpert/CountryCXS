package com.example.countrycxs.dto.fast.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FastUpdateCountryRequest {

    @NotBlank
    @Size(min = 2, max = 2)
    private String countryCode;

    @NotBlank
    private String countryName;

    @NotBlank
    private String currencyCode;
}