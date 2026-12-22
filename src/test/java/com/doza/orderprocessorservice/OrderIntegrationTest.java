package com.doza.orderprocessorservice;

import com.doza.orderprocessorservice.domain.AuditEventType;
import com.doza.orderprocessorservice.domain.ChannelType;
import com.doza.orderprocessorservice.domain.dto.CreateOrderRequest;
import com.doza.orderprocessorservice.exeptions.BusinessRuleException;
import com.doza.orderprocessorservice.repository.AuditRepository;
import com.doza.orderprocessorservice.repository.OrderRepository;
import com.doza.orderprocessorservice.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Testcontainers
class OrderIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private AuditRepository auditRepository;

    @BeforeEach
    void setUp() {
        auditRepository.deleteAll();
        orderRepository.deleteAll();
    }

    @Test
    void createOrder_savesOrderAndAuditLog_whenAmountIsValid() {
        var request = new CreateOrderRequest(
                "alice@example.com",
                "123-123-123",
                "valid order",
                new BigDecimal("100.00"),
                ChannelType.EMAIL
        );

        var created = orderService.createOrder(
                request.customerEmail(),
                request.customerPhone(),
                request.description(),
                request.amount(),
                request.channelType()
        );

        assertThat(created.id()).isNotNull();
        assertThat(orderRepository.count()).isEqualTo(1);
        assertThat(auditRepository.count()).isEqualTo(1);

        var savedOrder = orderService.getOrder(created.id());
        assertThat(savedOrder).isPresent();
        assertThat(savedOrder.get().getCustomerEmail()).isEqualTo("alice@example.com");

        var auditLog = auditRepository.findAll().getFirst();
        assertThat(auditLog.getAuditEventType()).isEqualTo(AuditEventType.ORDER_CREATED);
    }

    @Test
    void createOrder_rejectsAndSavesAuditLog_whenAmountExceedsLimit() {
        var request = new CreateOrderRequest(
                "bob@example.com",
                "321-321-321",
                "too expensive order",
                new BigDecimal("999999.00"),
                ChannelType.EMAIL
        );

        assertThatThrownBy(() -> orderService.createOrder(
                request.customerEmail(),
                request.customerPhone(),
                request.description(),
                request.amount(),
                request.channelType()
        ))
                .isInstanceOf(BusinessRuleException.class)
                .hasMessageContaining("Amount");

        assertThat(orderRepository.count()).isZero();

        assertThat(auditRepository.count()).isEqualTo(1);
        var auditLog = auditRepository.findAll().getFirst();
        assertThat(auditLog.getAuditEventType()).isEqualTo(AuditEventType.ORDER_REJECTED);
        assertThat(auditLog.getDetails()).contains("bob@example.com");
    }
}
