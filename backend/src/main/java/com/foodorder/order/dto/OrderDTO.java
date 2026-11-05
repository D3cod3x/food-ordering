package com.foodorder.order.dto;

import com.foodorder.order.model.OrderStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Zamówienie")
public class OrderDTO {

    @Schema(description = "ID zamówienia", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Numer zamówienia", example = "ORD-A1B2C3D4", accessMode = Schema.AccessMode.READ_ONLY)
    private String orderNumber;

    @Schema(description = "Status zamówienia", example = "PENDING", accessMode = Schema.AccessMode.READ_ONLY)
    private OrderStatus status;

    @Schema(description = "Całkowita cena", example = "82.00", accessMode = Schema.AccessMode.READ_ONLY)
    private BigDecimal totalPrice;

    @Schema(description = "Data zamówienia", example = "2024-12-10T18:30:00", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime orderDate;

    @Schema(description = "Adres dostawy", example = "ul. Testowa 123, Warszawa", required = true)
    private String deliveryAddress;

    @Schema(description = "ID klienta", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long customerId;

    @Schema(description = "Imię i nazwisko klienta", example = "Jan Kowalski", accessMode = Schema.AccessMode.READ_ONLY)
    private String customerName;

    @Schema(description = "ID restauracji", example = "1", required = true)
    private Long restaurantId;

    @Schema(description = "Nazwa restauracji", example = "Pizzeria Bella Italia", accessMode = Schema.AccessMode.READ_ONLY)
    private String restaurantName;

    @Schema(description = "Pozycje w zamówieniu")
    private List<OrderItemDTO> orderItems;
}