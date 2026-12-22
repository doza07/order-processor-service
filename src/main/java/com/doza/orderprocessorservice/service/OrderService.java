package com.doza.orderprocessorservice.service;

import com.doza.orderprocessorservice.config.OrderProperties;
import com.doza.orderprocessorservice.domain.ChannelType;
import com.doza.orderprocessorservice.domain.Order;
import com.doza.orderprocessorservice.domain.dto.OrderResponse;
import com.doza.orderprocessorservice.exeptions.BusinessRuleException;
import com.doza.orderprocessorservice.notification.NotificationSender;
import com.doza.orderprocessorservice.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final Map<ChannelType, NotificationSender> senders;
    private final OrderRepository orderRepository;
    private final AuditService auditService;
    private final OrderProperties orderProperties;

    public OrderService(List<NotificationSender> senderList, OrderRepository orderRepository, AuditService auditService, OrderProperties orderProperties) {
        this.senders = senderList.stream()
                .collect(Collectors.toMap(NotificationSender::getChannel, Function.identity()));
        this.orderRepository = orderRepository;
        this.auditService = auditService;
        this.orderProperties = orderProperties;
    }

    @Transactional(readOnly = true)
    public Optional<Order> getOrder(UUID id) {
        return orderRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Order> getOrders() {
        return orderRepository.findAll();
    }

    @Transactional(rollbackFor = Exception.class)
    public OrderResponse createOrder(
            String customerEmail,
            String customerPhone,
            String description,
            BigDecimal amount,
            ChannelType channelType
    ) {
        if (amount.compareTo(orderProperties.maxAmount()) > 0) {
            String attemptRef = "REJECTED-" + UUID.randomUUID();
            auditService.logRejected(attemptRef, "Amount exceeds limit: " + orderProperties.maxAmount() + " for " + customerEmail);
            throw new BusinessRuleException("Amount cannot be greater than: " + orderProperties.maxAmount());
        }

        Order order = orderRepository.save(new Order(
                customerEmail,
                customerPhone,
                description,
                amount,
                channelType
        ));


        auditService.logCreated(order.getId().toString(), "Order created");

        NotificationSender sender = senders.get(channelType);
        if (sender != null) {
            sender.send(order);
        }
        return OrderResponse.from(order);
    }
}
