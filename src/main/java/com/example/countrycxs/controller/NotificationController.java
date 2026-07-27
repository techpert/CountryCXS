package com.example.countrycxs.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.countrycxs.dto.fast.request.SendNotificationRequest;
import com.example.countrycxs.dto.fast.response.NotificationResponse;
import com.example.countrycxs.processor.NotificationProcessor;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/notifications")
@Tag(name = "Notification API", description = "Notification Management APIs")
public class NotificationController {

    private final NotificationProcessor notificationProcessor;

    @Operation(summary = "Send Email")
    @PostMapping("/email")
    public NotificationResponse sendEmail(
            @Valid @RequestBody SendNotificationRequest request) {

        return notificationProcessor.sendEmail(request);
    }

    @Operation(summary = "Send SMS")
    @PostMapping("/sms")
    public NotificationResponse sendSms(
            @Valid @RequestBody SendNotificationRequest request) {

        return notificationProcessor.sendSms(request);
    }

}