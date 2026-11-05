package com.foodorder.restaurant.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Dane restauracji")
public class RestaurantDTO {

    @Schema(description = "ID restauracji", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "Nazwa restauracji jest wymagana")
    @Size(min = 3, max = 100, message = "Nazwa musi mieć od 3 do 100 znaków")
    @Schema(
            description = "Nazwa restauracji",
            example = "Nowa Restauracja XYZ",
            required = true
    )
    private String name;

    @Size(max = 1000, message = "Opis nie może przekraczać 1000 znaków")
    @Schema(
            description = "Opis restauracji",
            example = "Przytulna restauracja serwująca dania kuchni śródziemnomorskiej"
    )
    private String description;

    @NotBlank(message = "Typ kuchni jest wymagany")
    @Schema(
            description = "Typ kuchni",
            example = "Śródziemnomorska",
            required = true
    )
    private String cuisineType;

    @Min(value = 0, message = "Ocena nie może być mniejsza niż 0")
    @Max(value = 5, message = "Ocena nie może być większa niż 5")
    @Schema(
            description = "Ocena restauracji (0-5)",
            example = "4.2"
    )
    private Double rating;

    @Schema(
            description = "URL zdjęcia restauracji",
            example = "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4"
    )
    private String imageUrl;
}