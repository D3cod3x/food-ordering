package com.foodorder.menu.service;

import com.foodorder.menu.dto.MenuItemDTO;
import com.foodorder.menu.dto.MenuItemMapper;
import com.foodorder.menu.model.MenuItem;
import com.foodorder.menu.repository.MenuItemRepository;
import com.foodorder.restaurant.model.Restaurant;
import com.foodorder.restaurant.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final RestaurantRepository restaurantRepository;
    private final MenuItemMapper menuItemMapper;

    public List<MenuItemDTO> getAllMenuItems() {
        return menuItemMapper.toDTOList(menuItemRepository.findAll());
    }

    public Page<MenuItemDTO> getAllMenuItems(Pageable pageable) {
        return menuItemRepository.findAll(pageable)
                .map(menuItemMapper::toDTO);
    }

    public List<MenuItemDTO> getMenuItemsByRestaurantId(Long restaurantId) {
        return menuItemMapper.toDTOList(menuItemRepository.findByRestaurantId(restaurantId));
    }

    public MenuItemDTO getMenuItemById(Long id) {
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MenuItem not found with id: " + id));
        return menuItemMapper.toDTO(menuItem);
    }

    @Transactional
    public MenuItemDTO createMenuItem(MenuItemDTO menuItemDTO) {
        Restaurant restaurant = restaurantRepository.findById(menuItemDTO.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + menuItemDTO.getRestaurantId()));

        MenuItem menuItem = menuItemMapper.toEntity(menuItemDTO);
        menuItem.setRestaurant(restaurant);

        MenuItem savedMenuItem = menuItemRepository.save(menuItem);
        return menuItemMapper.toDTO(savedMenuItem);
    }

    @Transactional
    public MenuItemDTO updateMenuItem(Long id, MenuItemDTO menuItemDTO) {
        MenuItem existingMenuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MenuItem not found with id: " + id));

        existingMenuItem.setName(menuItemDTO.getName());
        existingMenuItem.setDescription(menuItemDTO.getDescription());
        existingMenuItem.setPrice(menuItemDTO.getPrice());
        existingMenuItem.setCategory(menuItemDTO.getCategory());
        existingMenuItem.setImageUrl(menuItemDTO.getImageUrl());
        existingMenuItem.setAvailable(menuItemDTO.getAvailable());

        if (menuItemDTO.getRestaurantId() != null &&
                !existingMenuItem.getRestaurant().getId().equals(menuItemDTO.getRestaurantId())) {
            Restaurant restaurant = restaurantRepository.findById(menuItemDTO.getRestaurantId())
                    .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + menuItemDTO.getRestaurantId()));
            existingMenuItem.setRestaurant(restaurant);
        }

        MenuItem updatedMenuItem = menuItemRepository.save(existingMenuItem);
        return menuItemMapper.toDTO(updatedMenuItem);
    }

    @Transactional
    public void deleteMenuItem(Long id) {
        if (!menuItemRepository.existsById(id)) {
            throw new RuntimeException("MenuItem not found with id: " + id);
        }
        menuItemRepository.deleteById(id);
    }
}