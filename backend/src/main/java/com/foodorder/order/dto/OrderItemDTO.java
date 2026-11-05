package com.foodorder.order.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Pozycja w zamówieniu")
public class OrderItemDTO {

    @Schema(description = "ID pozycji", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Ilość", example = "2", required = true)
    private Integer quantity;

    @Schema(description = "Cena jednostkowa", example = "25.00", accessMode = Schema.AccessMode.READ_ONLY)
    private BigDecimal price;

    @Schema(description = "ID pozycji menu", example = "1", required = true)
    private Long menuItemId;

    @Schema(description = "Nazwa dania", example = "Pizza Margherita", accessMode = Schema.AccessMode.READ_ONLY)
    private String menuItemName;
}