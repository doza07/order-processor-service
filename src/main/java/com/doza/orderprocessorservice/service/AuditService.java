package com.doza.orderprocessorservice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional(propagation = Propagation.REQUIRES_NEW)
public class AuditService {

    public void logRejected(UUID id, String rejectText) {
        System.out.println("Save reject: " + rejectText + " for id: " + id);
    }
}
