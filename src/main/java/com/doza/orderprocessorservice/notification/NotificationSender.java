package com.doza.orderprocessorservice.notification;

import com.doza.orderprocessorservice.domain.ChannelType;
import com.doza.orderprocessorservice.domain.Order;

public interface NotificationSender {

    void send(Order order);

    ChannelType getChannel();
}
