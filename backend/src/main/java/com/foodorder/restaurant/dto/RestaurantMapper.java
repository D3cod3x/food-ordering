package com.foodorder.restaurant.dto;

import com.foodorder.restaurant.model.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RestaurantMapper {

    @Mapping(target = "menuItems", ignore = true)
    @Mapping(target = "orders", ignore = true)
    Restaurant toEntity(RestaurantDTO dto);

    RestaurantDTO toDTO(Restaurant restaurant);

    List<RestaurantDTO> toDTOList(List<Restaurant> restaurants);
}