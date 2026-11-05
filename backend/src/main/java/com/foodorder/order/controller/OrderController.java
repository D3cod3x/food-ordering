package com.foodorder.order.controller;

import com.foodorder.order.dto.CreateOrderRequest;
import com.foodorder.order.dto.OrderDTO;
import com.foodorder.order.model.OrderStatus;
import com.foodorder.order.service.OrderService;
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
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Order", description = "API zarządzania zamówieniami (wymaga autoryzacji)")
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    @Operation(summary = "Pobierz wszystkie zamówienia")
    @ApiResponse(responseCode = "200", description = "Lista zamówień")
    public ResponseEntity<List<OrderDTO>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/page")
    @Operation(
            summary = "Pobierz zamówienia z paginacją i filtrami (SFWP)",
            description = "Zwraca zamówienia z filtrowaniem po statusie, kliencie, restauracji, dacie i wyszukiwaniu po numerze"
    )
    @ApiResponse(responseCode = "200", description = "Strona zamówień")
    public ResponseEntity<Page<OrderDTO>> getAllOrdersPaged(
            @Parameter(description = "Status zamówienia") @RequestParam(required = false) OrderStatus status,
            @Parameter(description = "ID klienta") @RequestParam(required = false) Long customerId,
            @Parameter(description = "ID restauracji") @RequestParam(required = false) Long restaurantId,
            @Parameter(description = "Data od (ISO format)") @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateFrom,
            @Parameter(description = "Data do (ISO format)") @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateTo,
            @Parameter(description = "Wyszukiwanie po numerze zamówienia") @RequestParam(required = false) String search,
            @Parameter(description = "Parametry paginacji") Pageable pageable) {
        return ResponseEntity.ok(orderService.getAllOrders(
                status, customerId, restaurantId, dateFrom, dateTo, search, pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Pobierz zamówienie po ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Zamówienie znalezione"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono")
    })
    public ResponseEntity<OrderDTO> getOrderById(
            @Parameter(description = "ID zamówienia") @PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @GetMapping("/number/{orderNumber}")
    @Operation(summary = "Pobierz zamówienie po numerze")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Zamówienie znalezione"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono")
    })
    public ResponseEntity<OrderDTO> getOrderByOrderNumber(
            @Parameter(description = "Numer zamówienia", example = "ORD-A1B2C3D4") @PathVariable String orderNumber) {
        return ResponseEntity.ok(orderService.getOrderByOrderNumber(orderNumber));
    }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Pobierz zamówienia klienta")
    @ApiResponse(responseCode = "200", description = "Lista zamówień klienta")
    public ResponseEntity<List<OrderDTO>> getOrdersByCustomer(
            @Parameter(description = "ID klienta") @PathVariable Long customerId) {
        return ResponseEntity.ok(orderService.getOrdersByCustomerId(customerId));
    }

    @PostMapping
    @Operation(
            summary = "Utwórz nowe zamówienie",
            description = "Tworzy zamówienie z pozycjami menu. System automatycznie oblicza cenę."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Zamówienie utworzone"),
            @ApiResponse(responseCode = "400", description = "Nieprawidłowe dane lub produkt niedostępny"),
            @ApiResponse(responseCode = "404", description = "Klient lub restauracja nie istnieje")
    })
    public ResponseEntity<OrderDTO> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderService.createOrder(request));
    }

    @PatchMapping("/{id}/status")
    @Operation(
            summary = "Zmień status zamówienia",
            description = "Aktualizuje status zamówienia (PENDING, CONFIRMED, PREPARING, OUT_FOR_DELIVERY, DELIVERED, CANCELLED)"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Status zaktualizowany"),
            @ApiResponse(responseCode = "404", description = "Zamówienie nie znalezione")
    })
    public ResponseEntity<OrderDTO> updateOrderStatus(
            @Parameter(description = "ID zamówienia") @PathVariable Long id,
            @Parameter(description = "Nowy status") @RequestParam OrderStatus status) {
        return ResponseEntity.ok(orderService.updateOrderStatus(id, status));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Usuń zamówienie")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Zamówienie usunięte"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono")
    })
    public ResponseEntity<Void> deleteOrder(@Parameter(description = "ID zamówienia") @PathVariable Long id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}