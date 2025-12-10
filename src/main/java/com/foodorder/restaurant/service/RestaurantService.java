package com.foodorder.restaurant.service;

import com.foodorder.restaurant.dto.RestaurantDTO;
import com.foodorder.restaurant.dto.RestaurantMapper;
import com.foodorder.restaurant.model.Restaurant;
import com.foodorder.restaurant.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.foodorder.restaurant.specification.RestaurantSpecification;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final RestaurantMapper restaurantMapper;

    public List<RestaurantDTO> getAllRestaurants() {
        return restaurantMapper.toDTOList(restaurantRepository.findAll());
    }

    public Page<RestaurantDTO> getAllRestaurants(
            String cuisineType,
            Double minRating,
            String search,
            Pageable pageable) {

        Specification<Restaurant> spec = (root, query, criteriaBuilder) ->
                criteriaBuilder.conjunction();

        if (cuisineType != null && !cuisineType.isEmpty()) {
            spec = spec.and(RestaurantSpecification.hasCuisineType(cuisineType));
        }

        if (minRating != null) {
            spec = spec.and(RestaurantSpecification.hasMinRating(minRating));
        }

        if (search != null && !search.isEmpty()) {
            spec = spec.and(RestaurantSpecification.searchByName(search));
        }

        return restaurantRepository.findAll(spec, pageable)
                .map(restaurantMapper::toDTO);
    }

    public RestaurantDTO getRestaurantById(Long id) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));
        return restaurantMapper.toDTO(restaurant);
    }

    @Transactional
    public RestaurantDTO createRestaurant(RestaurantDTO restaurantDTO) {
        Restaurant restaurant = restaurantMapper.toEntity(restaurantDTO);
        Restaurant savedRestaurant = restaurantRepository.save(restaurant);
        return restaurantMapper.toDTO(savedRestaurant);
    }

    @Transactional
    public RestaurantDTO updateRestaurant(Long id, RestaurantDTO restaurantDTO) {
        Restaurant existingRestaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));

        existingRestaurant.setName(restaurantDTO.getName());
        existingRestaurant.setDescription(restaurantDTO.getDescription());
        existingRestaurant.setCuisineType(restaurantDTO.getCuisineType());
        existingRestaurant.setRating(restaurantDTO.getRating());
        existingRestaurant.setImageUrl(restaurantDTO.getImageUrl());

        Restaurant updatedRestaurant = restaurantRepository.save(existingRestaurant);
        return restaurantMapper.toDTO(updatedRestaurant);
    }

    @Transactional
    public void deleteRestaurant(Long id) {
        if (!restaurantRepository.existsById(id)) {
            throw new RuntimeException("Restaurant not found with id: " + id);
        }
        restaurantRepository.deleteById(id);
    }
}