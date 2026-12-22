package com.doza.orderprocessorservice.notification;

import com.doza.orderprocessorservice.domain.ChannelType;
import com.doza.orderprocessorservice.domain.Order;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationSender implements NotificationSender {

    @Override
    public void send(Order order) {
        System.out.println("Send with email");
    }

    @Override
    public ChannelType getChannel() {
        return ChannelType.EMAIL;
    }
}
