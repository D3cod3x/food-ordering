package com.foodorder.order.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request do tworzenia zamówienia")
public class CreateOrderRequest {

    @NotNull(message = "ID klienta jest wymagane")
    @Schema(description = "ID klienta", example = "1", required = true)
    private Long customerId;

    @NotNull(message = "ID restauracji jest wymagane")
    @Schema(description = "ID restauracji", example = "1", required = true)
    private Long restaurantId;

    @NotNull(message = "Adres dostawy jest wymagany")
    @Schema(description = "Adres dostawy", example = "ul. Testowa 123, 00-001 Warszawa", required = true)
    private String deliveryAddress;

    @NotEmpty(message = "Zamówienie musi zawierać przynajmniej jedną pozycję")
    @Schema(description = "Lista pozycji do zamówienia", required = true)
    private List<OrderItemRequest> items;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "Pozycja w zamówieniu")
    public static class OrderItemRequest {

        @NotNull(message = "ID pozycji menu jest wymagane")
        @Schema(description = "ID pozycji menu", example = "1", required = true)
        private Long menuItemId;

        @NotNull(message = "Ilość jest wymagana")
        @Positive(message = "Ilość musi być większa niż 0")
        @Schema(description = "Ilość", example = "2", required = true)
        private Integer quantity;
    }
}