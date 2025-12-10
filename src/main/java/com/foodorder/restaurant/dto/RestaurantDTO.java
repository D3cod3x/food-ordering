package com.foodorder.restaurant.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantDTO {
    private Long id;
    private String name;
    private String description;
    private String cuisineType;
    private Double rating;
    private String imageUrl;
}