package com.doza.orderprocessorservice.service;

import com.doza.orderprocessorservice.config.OrderProperties;
import com.doza.orderprocessorservice.domain.ChannelType;
import com.doza.orderprocessorservice.domain.Order;
import com.doza.orderprocessorservice.exeptions.BusinessRuleException;
import com.doza.orderprocessorservice.notification.NotificationSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final Map<ChannelType, NotificationSender> senders;
    private final AuditService auditService;
    private final OrderProperties orderProperties;

    public OrderService(List<NotificationSender> senderList, AuditService auditService, OrderProperties orderProperties) {
        this.senders = senderList.stream()
                .collect(Collectors.toMap(NotificationSender::getChannel, Function.identity()));
        this.auditService = auditService;
        this.orderProperties = orderProperties;
    }

    @Transactional(rollbackFor = Exception.class)
    //TODO Пока принимает ордер, тк других сущностей нет и возвращает булеан тоже
    public boolean createOrder(Order order) {
        if (order.getAmount().compareTo(orderProperties.maxAmount()) > 0) {
            auditService.logRejected(order.getId(), "Amount exceeds limit: " + orderProperties.maxAmount());
            throw new BusinessRuleException("Amount cannot be greater than: " + orderProperties.maxAmount());
        }
        // 1. Сохранение заказа в БД (orderRepository.save(order))
        // 2. Аудит успеха через auditService.logCreated(...)
        // 3. Выбор стратегии из Map<ChannelType, NotificationSender> и вызов send(...)
        System.out.println("Заказ создан");
        return true;
    }
}
