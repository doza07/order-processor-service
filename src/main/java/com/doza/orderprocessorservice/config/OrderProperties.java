package com.doza.orderprocessorservice.config;

import com.doza.orderprocessorservice.domain.ChannelType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;

@ConfigurationProperties(prefix = "app.orders")
@Validated
public record OrderProperties (
        @NotNull @Positive BigDecimal maxAmount,
        @NotNull ChannelType defaultChannel

){}
