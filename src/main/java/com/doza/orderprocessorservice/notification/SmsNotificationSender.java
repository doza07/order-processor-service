package com.doza.orderprocessorservice.notification;

import com.doza.orderprocessorservice.domain.ChannelType;
import org.springframework.stereotype.Component;

@Component
public class SmsNotificationSender implements NotificationSender {

    @Override
    public void send() {
        System.out.println("Send with sms");
    }

    @Override
    public ChannelType getChannel() {
        return ChannelType.SMS;
    }
}
