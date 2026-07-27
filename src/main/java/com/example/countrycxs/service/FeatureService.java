package com.example.countrycxs.service;

import java.util.List;

import com.example.countrycxs.dto.fast.response.FeatureResponse;

public interface FeatureService {

    List<FeatureResponse> getAll();

    FeatureResponse get(String featureName);

    FeatureResponse update(String featureName,
                           Boolean enabled);

}