package com.foodorder.menu.dto;

import com.foodorder.menu.model.MenuItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MenuItemMapper {

    @Mapping(target = "restaurantId", source = "restaurant.id")
    @Mapping(target = "restaurantName", source = "restaurant.name")
    MenuItemDTO toDTO(MenuItem menuItem);

    @Mapping(target = "restaurant", ignore = true)
    @Mapping(target = "orderItems", ignore = true)
    MenuItem toEntity(MenuItemDTO dto);

    List<MenuItemDTO> toDTOList(List<MenuItem> menuItems);
}