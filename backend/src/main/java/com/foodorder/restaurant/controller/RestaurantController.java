package com.foodorder.restaurant.controller;

import com.foodorder.restaurant.dto.RestaurantDTO;
import com.foodorder.restaurant.service.RestaurantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
@Tag(name = "Restaurant", description = "API zarządzania restauracjami")
public class RestaurantController {

    private final RestaurantService restaurantService;

    @GetMapping
    @Operation(
            summary = "Pobierz wszystkie restauracje",
            description = "Zwraca listę wszystkich restauracji w systemie"
    )
    @ApiResponse(responseCode = "200", description = "Lista restauracji pobrana pomyślnie")
    public ResponseEntity<List<RestaurantDTO>> getAllRestaurants() {
        return ResponseEntity.ok(restaurantService.getAllRestaurants());
    }

    @GetMapping("/page")
    @Operation(
            summary = "Pobierz restauracje z paginacją i filtrami (SFWP)",
            description = "Zwraca stronicowaną listę restauracji z możliwością sortowania, filtrowania i wyszukiwania"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Strona restauracji pobrana pomyślnie"),
            @ApiResponse(responseCode = "400", description = "Nieprawidłowe parametry")
    })
    public ResponseEntity<Page<RestaurantDTO>> getAllRestaurantsPaged(
            @Parameter(description = "Typ kuchni (np. Włoska, Japońska)")
            @RequestParam(required = false) String cuisineType,

            @Parameter(description = "Minimalna ocena (0-5)")
            @RequestParam(required = false) Double minRating,

            @Parameter(description = "Wyszukiwanie po nazwie lub opisie")
            @RequestParam(required = false) String search,

            @Parameter(description = "Parametry paginacji (page, size, sort)")
            Pageable pageable) {
        return ResponseEntity.ok(restaurantService.getAllRestaurants(cuisineType, minRating, search, pageable));
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Pobierz restaurację po ID",
            description = "Zwraca szczegóły konkretnej restauracji"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Restauracja znaleziona"),
            @ApiResponse(responseCode = "404", description = "Restauracja nie znaleziona")
    })
    public ResponseEntity<RestaurantDTO> getRestaurantById(
            @Parameter(description = "ID restauracji") @PathVariable Long id) {
        return ResponseEntity.ok(restaurantService.getRestaurantById(id));
    }

    @PostMapping
    @SecurityRequirement(name = "bearerAuth")
    @Operation(
            summary = "Utwórz nową restaurację",
            description = "Dodaje nową restaurację do systemu. Wymaga autoryzacji."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Restauracja utworzona pomyślnie"),
            @ApiResponse(responseCode = "400", description = "Nieprawidłowe dane"),
            @ApiResponse(responseCode = "401", description = "Brak autoryzacji")
    })
    public ResponseEntity<RestaurantDTO> createRestaurant(
            @Valid @RequestBody RestaurantDTO restaurantDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(restaurantService.createRestaurant(restaurantDTO));
    }

    @PutMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(
            summary = "Zaktualizuj restaurację",
            description = "Aktualizuje dane istniejącej restauracji. Wymaga autoryzacji."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Restauracja zaktualizowana"),
            @ApiResponse(responseCode = "404", description = "Restauracja nie znaleziona"),
            @ApiResponse(responseCode = "401", description = "Brak autoryzacji")
    })
    public ResponseEntity<RestaurantDTO> updateRestaurant(
            @Parameter(description = "ID restauracji") @PathVariable Long id,
            @Valid @RequestBody RestaurantDTO restaurantDTO) {
        return ResponseEntity.ok(restaurantService.updateRestaurant(id, restaurantDTO));
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(
            summary = "Usuń restaurację",
            description = "Usuwa restaurację z systemu. Wymaga autoryzacji."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Restauracja usunięta"),
            @ApiResponse(responseCode = "404", description = "Restauracja nie znaleziona"),
            @ApiResponse(responseCode = "401", description = "Brak autoryzacji")
    })
    public ResponseEntity<Void> deleteRestaurant(
            @Parameter(description = "ID restauracji") @PathVariable Long id) {
        restaurantService.deleteRestaurant(id);
        return ResponseEntity.noContent().build();
    }
}