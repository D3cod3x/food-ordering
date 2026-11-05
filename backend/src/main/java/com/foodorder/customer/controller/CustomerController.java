package com.foodorder.customer.controller;

import com.foodorder.customer.dto.CustomerDTO;
import com.foodorder.customer.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Customer", description = "API zarządzania klientami (wymaga autoryzacji)")
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping
    @Operation(summary = "Pobierz wszystkich klientów")
    @ApiResponse(responseCode = "200", description = "Lista klientów")
    public ResponseEntity<List<CustomerDTO>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Pobierz klienta po ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Klient znaleziony"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono")
    })
    public ResponseEntity<CustomerDTO> getCustomerById(
            @Parameter(description = "ID klienta") @PathVariable Long id) {
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Pobierz klienta po emailu")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Klient znaleziony"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono")
    })
    public ResponseEntity<CustomerDTO> getCustomerByEmail(
            @Parameter(description = "Email klienta") @PathVariable String email) {
        return ResponseEntity.ok(customerService.getCustomerByEmail(email));
    }

    @PostMapping
    @Operation(summary = "Utwórz nowego klienta")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Klient utworzony"),
            @ApiResponse(responseCode = "400", description = "Nieprawidłowe dane")
    })
    public ResponseEntity<CustomerDTO> createCustomer(@Valid @RequestBody CustomerDTO customerDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(customerService.createCustomer(customerDTO));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Zaktualizuj dane klienta")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Zaktualizowano"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono")
    })
    public ResponseEntity<CustomerDTO> updateCustomer(
            @Parameter(description = "ID klienta") @PathVariable Long id,
            @Valid @RequestBody CustomerDTO customerDTO) {
        return ResponseEntity.ok(customerService.updateCustomer(id, customerDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Usuń klienta")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Usunięto"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono")
    })
    public ResponseEntity<Void> deleteCustomer(@Parameter(description = "ID klienta") @PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
}