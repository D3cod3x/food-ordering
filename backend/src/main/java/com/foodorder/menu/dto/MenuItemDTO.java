package com.foodorder.menu.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Pozycja menu")
public class MenuItemDTO {

    @Schema(description = "ID pozycji menu", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "Nazwa jest wymagana")
    @Size(min = 3, max = 100)
    @Schema(description = "Nazwa dania", example = "Pizza Capricciosa", required = true)
    private String name;

    @Size(max = 1000)
    @Schema(description = "Opis dania", example = "Pizza z szynką, pieczarkami i oliwkami")
    private String description;

    @NotNull(message = "Cena jest wymagana")
    @DecimalMin(value = "0.01", message = "Cena musi być większa niż 0")
    @Schema(description = "Cena", example = "28.50", required = true)
    private BigDecimal price;

    @Schema(description = "Kategoria", example = "Pizza")
    private String category;

    @Schema(description = "URL zdjęcia", example = "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38")
    private String imageUrl;

    @NotNull
    @Schema(description = "Czy dostępne", example = "true", required = true)
    private Boolean available;

    @NotNull(message = "ID restauracji jest wymagane")
    @Schema(description = "ID restauracji", example = "1", required = true)
    private Long restaurantId;

    @Schema(description = "Nazwa restauracji", example = "Pizzeria Bella Italia", accessMode = Schema.AccessMode.READ_ONLY)
    private String restaurantName;
}