package com.doza.orderprocessorservice;

import com.doza.orderprocessorservice.controller.OrderController;
import com.doza.orderprocessorservice.domain.ChannelType;
import com.doza.orderprocessorservice.domain.OrderStatus;
import com.doza.orderprocessorservice.domain.dto.CreateOrderRequest;
import com.doza.orderprocessorservice.domain.dto.OrderResponse;
import com.doza.orderprocessorservice.exeptions.BusinessRuleException;
import com.doza.orderprocessorservice.exeptions.OrderNotFoundException;
import com.doza.orderprocessorservice.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private OrderService orderService;

    @Test
    void create_returns201_whenOrderIsValid() throws Exception {
        UUID orderId = UUID.randomUUID();
        var request = new CreateOrderRequest(
                "alice@example.com", "123-123-123", "test", new BigDecimal("100"), ChannelType.EMAIL);
        var response = new OrderResponse(orderId, OrderStatus.CREATED, new BigDecimal("100"), Instant.now());

        when(orderService.createOrder(
                anyString(), any(), anyString(), any(BigDecimal.class), any(ChannelType.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/v1/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(orderId.toString()))
                .andExpect(jsonPath("$.status").value("CREATED"))
                .andExpect(jsonPath("$.amount").value(100));
    }

    @Test
    void create_returns400_whenOrderIsNotValid() throws Exception {
        String invalidRequestJson = """
            {
              "customerEmail": null,
              "customerPhone": "123-123-123",
              "description": "test",
              "amount": 100,
              "channelType": "EMAIL"
            }
            """;

        mockMvc.perform(post("/api/v1/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.title").value("Bad Request"))
                .andExpect(jsonPath("$.detail").exists());

        verifyNoInteractions(orderService);
    }

    @Test
    void getById_returns404_whenOrderNotFound() throws Exception {
        UUID orderId = UUID.randomUUID();
        when(orderService.getOrder(orderId))
                .thenThrow(new OrderNotFoundException("Order not found: " + orderId));

        mockMvc.perform(get("/api/v1/orders/{id}", orderId))
                .andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.title").value("Not Found"))
                .andExpect(jsonPath("$.detail").value("Order not found: " + orderId));
    }

    @Test
    void create_returns422_whenAmountExceedsLimit() throws Exception {
        String requestJson = """
            {
              "customerEmail": "alice@example.com",
              "customerPhone": "123-123-123",
              "description": "expensive order",
              "amount": 999999,
              "channelType": "EMAIL"
            }
            """;

        when(orderService.createOrder(
                anyString(), any(), anyString(), any(BigDecimal.class), any(ChannelType.class)))
                .thenThrow(new BusinessRuleException("Amount exceeds limit"));

        mockMvc.perform(post("/api/v1/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(422))
                .andExpect(jsonPath("$.title").exists())
                .andExpect(jsonPath("$.detail").value("Amount exceeds limit"));
    }
}
