package com.onpoint.hvac.notification;

public interface SmsGateway {

    SmsDeliveryResult send(SmsMessage message);
}
