package com.example.countrycxs.validator;

import org.springframework.stereotype.Component;

import com.example.countrycxs.dto.request.CreateCountryRequest;
import com.example.countrycxs.dto.request.PatchCountryRequest;
import com.example.countrycxs.dto.request.UpdateCountryRequest;
import com.example.countrycxs.exception.ValidationException;



@Component
public class CountryValidator {

    public void validateCreate(CreateCountryRequest request) {

        validateCountryCode(request.getCode());

        validateCurrency(request.getCurrency());
    }

    public void validateUpdate(String code,
                               UpdateCountryRequest request) {

        validateCountryCode(code);

        validateCountryCode(request.getCountryCode());

        validateCurrency(request.getCurrencyCode());
    }

    public void validatePatch(String code,
                              PatchCountryRequest request) {

        validateCountryCode(code);

        if (request.getEnabled() == null) {
            throw new ValidationException("enabled cannot be null.");
        }
    }

    public void validateDelete(String code) {

        validateCountryCode(code);
    }

    public void validateCountryCode(String code) {

        if (code == null || code.isBlank()) {
            throw new ValidationException("Country code cannot be blank.");
        }

        if (code.length() != 2) {
            throw new ValidationException("Country code must be exactly 2 characters.");
        }
    }

    public void validateCurrency(String currency) {

        if (currency == null || currency.isBlank()) {
            throw new ValidationException("Currency cannot be blank.");
        }

        if (currency.length() != 3) {
            throw new ValidationException("Currency code must be exactly 3 characters.");
        }
    }

}