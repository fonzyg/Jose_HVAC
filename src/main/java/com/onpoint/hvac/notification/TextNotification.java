package com.onpoint.hvac.notification;

import java.time.Instant;

public record TextNotification(
        Instant createdAt,
        String recipientPhoneNumber,
        String message,
        String providerStatus,
        String providerReference
) {
}
