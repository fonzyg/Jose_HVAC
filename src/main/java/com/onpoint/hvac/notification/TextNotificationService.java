package com.onpoint.hvac.notification;

import com.onpoint.hvac.service.ScheduleService.SavedScheduleRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class TextNotificationService {

    private final SmsGateway smsGateway;
    private final String adminPhoneNumber;
    private final CopyOnWriteArrayList<TextNotification> notifications = new CopyOnWriteArrayList<>();

    public TextNotificationService(
            SmsGateway smsGateway,
            @Value("${notifications.sms.admin-phone-number:801-555-0100}") String adminPhoneNumber
    ) {
        this.smsGateway = smsGateway;
        this.adminPhoneNumber = adminPhoneNumber;
    }

    public TextNotification sendNewJobNotification(SavedScheduleRequest request) {
        var smsMessage = new SmsMessage(adminPhoneNumber, buildMessage(request));
        var deliveryResult = smsGateway.send(smsMessage);
        var notification = new TextNotification(
                Instant.now(),
                adminPhoneNumber,
                smsMessage.body(),
                deliveryResult.providerStatus(),
                deliveryResult.providerReference()
        );

        notifications.add(0, notification);
        return notification;
    }

    public List<TextNotification> recentNotifications() {
        return notifications.stream()
                .limit(10)
                .toList();
    }

    private String buildMessage(SavedScheduleRequest request) {
        var preferredDate = request.preferredDate() == null ? "Flexible" : request.preferredDate().toString();
        var description = request.message() == null ? "No description provided" : request.message();
        return "New On Point HVAC job #" + request.id()
                + ": " + request.serviceNeeded()
                + " for " + request.fullName()
                + ". Phone: " + request.phoneNumber()
                + ". Preferred date: " + preferredDate
                + ". Description: " + abbreviate(description, 220);
    }

    private String abbreviate(String value, int maxLength) {
        if (value.length() <= maxLength) {
            return value;
        }
        return value.substring(0, maxLength - 3) + "...";
    }
}
