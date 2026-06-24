package com.onpoint.hvac.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ConsoleSmsGateway implements SmsGateway {

    private static final Logger log = LoggerFactory.getLogger(ConsoleSmsGateway.class);

    @Override
    public SmsDeliveryResult send(SmsMessage message) {
        var reference = "SMS-DEMO-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        log.info("Demo SMS notification sent to {} [{}]: {}", message.recipientPhoneNumber(), reference, message.body());
        return new SmsDeliveryResult("LOGGED_ONLY", reference);
    }
}
