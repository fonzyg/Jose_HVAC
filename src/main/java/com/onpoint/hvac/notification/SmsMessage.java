package com.onpoint.hvac.notification;

public record SmsMessage(String recipientPhoneNumber, String body) {
}
