package com.example.countrycxs.service.impl;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.example.countrycxs.dto.fast.response.FeatureResponse;
import com.example.countrycxs.service.FeatureService;

@Service
public class FeatureServiceImpl implements FeatureService {

    private final Map<String, Boolean> features =
            new ConcurrentHashMap<>();

    public FeatureServiceImpl() {

        features.put("country-cache", true);
        features.put("audit-logging", true);
        features.put("beta-api", false);
    }

    @Override
    public List<FeatureResponse> getAll() {

        return features.entrySet()
                .stream()
                .map(entry -> new FeatureResponse(
                        entry.getKey(),
                        entry.getValue()))
                .toList();
    }

    @Override
    public FeatureResponse get(String featureName) {

        Boolean enabled = features.get(featureName);

        if (enabled == null) {
            enabled = false;
        }

        return new FeatureResponse(featureName, enabled);
    }

    @Override
    public FeatureResponse update(
            String featureName,
            Boolean enabled) {

        features.put(featureName, enabled);

        return new FeatureResponse(featureName, enabled);
    }

}