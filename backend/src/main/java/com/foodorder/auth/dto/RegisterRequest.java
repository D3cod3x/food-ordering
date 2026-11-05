package com.foodorder.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request rejestracji nowego użytkownika")
public class RegisterRequest {

    @NotBlank(message = "Username jest wymagany")
    @Size(min = 3, max = 50, message = "Username musi mieć od 3 do 50 znaków")
    @Schema(description = "Nazwa użytkownika", example = "jankowalski", required = true)
    private String username;

    @NotBlank(message = "Email jest wymagany")
    @Email(message = "Nieprawidłowy format email")
    @Schema(description = "Email", example = "jan.kowalski@example.com", required = true)
    private String email;

    @NotBlank(message = "Hasło jest wymagane")
    @Size(min = 6, message = "Hasło musi mieć minimum 6 znaków")
    @Schema(description = "Hasło", example = "password123", required = true)
    private String password;

    @NotBlank(message = "Imię jest wymagane")
    @Schema(description = "Imię", example = "Jan", required = true)
    private String firstName;

    @NotBlank(message = "Nazwisko jest wymagane")
    @Schema(description = "Nazwisko", example = "Kowalski", required = true)
    private String lastName;

    @NotBlank(message = "Telefon jest wymagany")
    @Pattern(regexp = "^[0-9]{9,15}$", message = "Telefon musi mieć 9-15 cyfr")
    @Schema(description = "Telefon", example = "123456789", required = true)
    private String phone;

    @NotBlank(message = "Adres jest wymagany")
    @Schema(description = "Adres", example = "ul. Kwiatowa 5, 00-001 Warszawa", required = true)
    private String address;
}