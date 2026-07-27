package com.example.countrycxs.dto.fast.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeatureResponse {

    private String featureName;

    private Boolean enabled;

}