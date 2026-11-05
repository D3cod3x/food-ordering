package com.foodorder.menu.controller;

import com.foodorder.menu.dto.MenuItemDTO;
import com.foodorder.menu.service.MenuItemService;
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

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/menu-items")
@RequiredArgsConstructor
@Tag(name = "Menu", description = "API zarządzania pozycjami menu")
public class MenuItemController {

    private final MenuItemService menuItemService;

    @GetMapping
    @Operation(summary = "Pobierz wszystkie pozycje menu")
    @ApiResponse(responseCode = "200", description = "Lista pozycji menu")
    public ResponseEntity<List<MenuItemDTO>> getAllMenuItems() {
        return ResponseEntity.ok(menuItemService.getAllMenuItems());
    }

    @GetMapping("/page")
    @Operation(
            summary = "Pobierz pozycje menu z paginacją i filtrami (SFWP)",
            description = "Zwraca pozycje z filtrowaniem po kategorii, cenie, dostępności, restauracji i wyszukiwaniu"
    )
    @ApiResponse(responseCode = "200", description = "Strona pozycji menu")
    public ResponseEntity<Page<MenuItemDTO>> getAllMenuItemsPaged(
            @Parameter(description = "Kategoria (Pizza, Sushi, Burgery)") @RequestParam(required = false) String category,
            @Parameter(description = "Czy dostępne") @RequestParam(required = false) Boolean available,
            @Parameter(description = "Minimalna cena") @RequestParam(required = false) BigDecimal minPrice,
            @Parameter(description = "Maksymalna cena") @RequestParam(required = false) BigDecimal maxPrice,
            @Parameter(description = "ID restauracji") @RequestParam(required = false) Long restaurantId,
            @Parameter(description = "Wyszukiwanie po nazwie lub opisie") @RequestParam(required = false) String search,
            @Parameter(description = "Parametry paginacji") Pageable pageable) {
        return ResponseEntity.ok(menuItemService.getAllMenuItems(
                category, available, minPrice, maxPrice, restaurantId, search, pageable));
    }

    @GetMapping("/restaurant/{restaurantId}")
    @Operation(summary = "Pobierz menu restauracji", description = "Zwraca wszystkie pozycje menu danej restauracji")
    @ApiResponse(responseCode = "200", description = "Menu restauracji")
    public ResponseEntity<List<MenuItemDTO>> getMenuItemsByRestaurant(
            @Parameter(description = "ID restauracji") @PathVariable Long restaurantId) {
        return ResponseEntity.ok(menuItemService.getMenuItemsByRestaurantId(restaurantId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Pobierz pozycję menu po ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pozycja znaleziona"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono")
    })
    public ResponseEntity<MenuItemDTO> getMenuItemById(
            @Parameter(description = "ID pozycji menu") @PathVariable Long id) {
        return ResponseEntity.ok(menuItemService.getMenuItemById(id));
    }

    @PostMapping
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Dodaj pozycję menu", description = "Wymaga autoryzacji")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Pozycja utworzona"),
            @ApiResponse(responseCode = "401", description = "Brak autoryzacji")
    })
    public ResponseEntity<MenuItemDTO> createMenuItem(@Valid @RequestBody MenuItemDTO menuItemDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(menuItemService.createMenuItem(menuItemDTO));
    }

    @PutMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Zaktualizuj pozycję menu", description = "Wymaga autoryzacji")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Zaktualizowano"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono"),
            @ApiResponse(responseCode = "401", description = "Brak autoryzacji")
    })
    public ResponseEntity<MenuItemDTO> updateMenuItem(
            @Parameter(description = "ID pozycji") @PathVariable Long id,
            @Valid @RequestBody MenuItemDTO menuItemDTO) {
        return ResponseEntity.ok(menuItemService.updateMenuItem(id, menuItemDTO));
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Usuń pozycję menu", description = "Wymaga autoryzacji")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Usunięto"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono"),
            @ApiResponse(responseCode = "401", description = "Brak autoryzacji")
    })
    public ResponseEntity<Void> deleteMenuItem(@Parameter(description = "ID pozycji") @PathVariable Long id) {
        menuItemService.deleteMenuItem(id);
        return ResponseEntity.noContent().build();
    }
}