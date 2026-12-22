package com.doza.orderprocessorservice.service;

import com.doza.orderprocessorservice.domain.AuditEventType;
import com.doza.orderprocessorservice.domain.AuditLog;
import com.doza.orderprocessorservice.repository.AuditRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional(propagation = Propagation.REQUIRES_NEW)
public class AuditService {

    private final AuditRepository auditRepository;

    @Autowired
    public AuditService(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    public void logRejected(String id, String rejectText) {
        auditRepository.save(new AuditLog(id, AuditEventType.ORDER_REJECTED, rejectText));
    }

    public void logCreated(String id, String text) {
        auditRepository.save(new AuditLog(id, AuditEventType.ORDER_CREATED, text));
    }
}
