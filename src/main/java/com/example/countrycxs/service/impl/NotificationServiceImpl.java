package com.example.countrycxs.service.impl;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.countrycxs.dto.fast.request.SendNotificationRequest;
import com.example.countrycxs.dto.fast.response.NotificationResponse;
import com.example.countrycxs.service.NotificationService;

@Service
public class NotificationServiceImpl implements NotificationService {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(NotificationServiceImpl.class);

    @Override
    public NotificationResponse sendEmail(
            SendNotificationRequest request) {

        LOGGER.info(
                "Sending email to {} with subject {}",
                request.getRecipient(),
                request.getSubject());

        return new NotificationResponse(
                "SUCCESS",
                "EMAIL-" + UUID.randomUUID());
    }

    @Override
    public NotificationResponse sendSms(
            SendNotificationRequest request) {

        LOGGER.info(
                "Sending SMS to {}",
                request.getRecipient());

        return new NotificationResponse(
                "SUCCESS",
                "SMS-" + UUID.randomUUID());
    }

}