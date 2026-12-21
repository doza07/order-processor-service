package com.doza.orderprocessorservice.notification;

import com.doza.orderprocessorservice.domain.ChannelType;

public interface NotificationSender {

    void send();

    ChannelType getChannel();
}
