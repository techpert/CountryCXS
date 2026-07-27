package com.example.countrycxs.service;

import com.example.countrycxs.dto.fast.request.SendNotificationRequest;
import com.example.countrycxs.dto.fast.response.NotificationResponse;

public interface NotificationService {

    NotificationResponse sendEmail(
            SendNotificationRequest request);

    NotificationResponse sendSms(
            SendNotificationRequest request);

}