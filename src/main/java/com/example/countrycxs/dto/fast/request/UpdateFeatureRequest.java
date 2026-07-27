package com.example.countrycxs.dto.fast.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateFeatureRequest {

    @NotNull(message = "Enabled flag is required")
    private Boolean enabled;

}