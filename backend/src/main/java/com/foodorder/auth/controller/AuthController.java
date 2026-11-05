package com.foodorder.auth.controller;

import com.foodorder.auth.dto.AuthResponse;
import com.foodorder.auth.dto.LoginRequest;
import com.foodorder.auth.dto.RegisterRequest;
import com.foodorder.auth.service.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "API autentykacji (rejestracja i logowanie)")
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    @Operation(
            summary = "Rejestracja nowego użytkownika",
            description = "Tworzy nowe konto użytkownika i zwraca token JWT. Automatycznie tworzy powiązanego klienta."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Użytkownik zarejestrowany pomyślnie"),
            @ApiResponse(responseCode = "400", description = "Nieprawidłowe dane lub username/email już istnieje"),
            @ApiResponse(responseCode = "500", description = "Błąd serwera")
    })
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authenticationService.register(request));
    }

    @PostMapping("/login")
    @Operation(
            summary = "Logowanie użytkownika",
            description = "Uwierzytelnia użytkownika i zwraca token JWT"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Zalogowano pomyślnie"),
            @ApiResponse(responseCode = "401", description = "Nieprawidłowy username lub hasło"),
            @ApiResponse(responseCode = "403", description = "Brak dostępu")
    })
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authenticationService.login(request));
    }
}