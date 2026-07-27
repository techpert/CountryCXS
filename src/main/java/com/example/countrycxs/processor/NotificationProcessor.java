package com.example.countrycxs.processor;

import org.springframework.stereotype.Component;

import com.example.countrycxs.dto.fast.request.SendNotificationRequest;
import com.example.countrycxs.dto.fast.response.NotificationResponse;
import com.example.countrycxs.service.NotificationService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class NotificationProcessor {

    private final NotificationService notificationService;

    public NotificationResponse sendEmail(
            SendNotificationRequest request) {

        return notificationService.sendEmail(request);
    }

    public NotificationResponse sendSms(
            SendNotificationRequest request) {

        return notificationService.sendSms(request);
    }

}