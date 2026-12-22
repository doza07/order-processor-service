package com.doza.orderprocessorservice.domain;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "audit_log")
public class AuditLog {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "order_reference")
    private String orderReference;
    @Column(name = "event_type")
    private AuditEventType auditEventType;
    @Column(name = "details")
    private String details;
    @Column(name = "created_at", insertable = false, updatable = false)
    private Instant createdAt;

    public AuditLog() {
    }

    public AuditLog(String orderReference, AuditEventType auditEventType, String details) {
        this.orderReference = orderReference;
        this.auditEventType = auditEventType;
        this.details = details;
    }

    public UUID getId() {
        return id;
    }

    public String getOrderReference() {
        return orderReference;
    }

    public AuditEventType getAuditEventType() {
        return auditEventType;
    }

    public String getDetails() {
        return details;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof AuditLog auditLog)) return false;
        return Objects.equals(id, auditLog.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "AuditLog{" +
                "id=" + id +
                ", orderReference='" + orderReference + '\'' +
                ", auditEventType=" + auditEventType +
                ", details='" + details + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
