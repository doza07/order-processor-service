package com.doza.orderprocessorservice.notification;

import com.doza.orderprocessorservice.domain.ChannelType;
import com.doza.orderprocessorservice.domain.Order;
import org.springframework.stereotype.Component;

@Component
public class SmsNotificationSender implements NotificationSender {

    @Override
    public void send(Order order) {
        System.out.println("Send with sms");
    }

    @Override
    public ChannelType getChannel() {
        return ChannelType.SMS;
    }
}
