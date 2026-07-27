package com.example.countrycxs.processor;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.countrycxs.dto.fast.request.UpdateFeatureRequest;
import com.example.countrycxs.dto.fast.response.FeatureResponse;
import com.example.countrycxs.service.FeatureService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class FeatureProcessor {

    private final FeatureService featureService;

    public List<FeatureResponse> getAll() {

        return featureService.getAll();
    }

    public FeatureResponse get(String featureName) {

        return featureService.get(featureName);
    }

    public FeatureResponse update(
            String featureName,
            UpdateFeatureRequest request) {

        return featureService.update(
                featureName,
                request.getEnabled());
    }

}