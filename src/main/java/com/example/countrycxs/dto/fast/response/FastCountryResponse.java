package com.example.countrycxs.dto.fast.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FastCountryResponse {

    private String countryCode;

    private String countryName;

    private String currencyCode;

    private Boolean active;
}