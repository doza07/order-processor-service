package com.doza.orderprocessorservice.domain.dto;

import com.doza.orderprocessorservice.domain.ChannelType;
import com.doza.orderprocessorservice.domain.Order;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CreateOrderRequest(
        @NotBlank @Email String customerEmail,
        String customerPhone,
        @NotBlank String description,
        @NotNull @Positive BigDecimal amount,
        ChannelType channelType
) { }
