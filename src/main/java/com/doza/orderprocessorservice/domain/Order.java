package com.doza.orderprocessorservice.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "customer_email")
    private String customerEmail;
    @Column(name = "customer_phone")
    private String customerPhone;
    @Column(name = "description")
    private String description;
    @Column(name = "amount")
    private BigDecimal amount;
    @Column(name = "status")
    private OrderStatus status;
    @Column(name = "channel")
    private ChannelType channelType;
    @Column(name = "created_at", insertable = false, updatable = false)
    private Instant createdAt;

    public Order() {
    }

    public Order(String customerEmail, String customerPhone, String description, BigDecimal amount, ChannelType channelType) {
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
        this.description = description;
        this.amount = amount;
        this.channelType = channelType;
        this.status = OrderStatus.CREATED;
    }

    public UUID getId() {
        return id;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public ChannelType getChannelType() {
        return channelType;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Order order)) return false;
        return Objects.equals(id, order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customerEmail='" + customerEmail + '\'' +
                ", customerPhone='" + customerPhone + '\'' +
                ", description='" + description + '\'' +
                ", amount=" + amount +
                ", status=" + status +
                ", channelType=" + channelType +
                ", createdAt=" + createdAt +
                '}';
    }
}
