package com.example.countrycxs.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateCountryRequest {

    @NotBlank
    @Size(min = 2, max = 2)
    private String code;

    @NotBlank
    private String name;

    @NotBlank
    private String currency;
}