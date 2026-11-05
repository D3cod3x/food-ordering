package com.foodorder.customer.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Dane klienta")
public class CustomerDTO {

    @Schema(description = "ID klienta", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "Imię jest wymagane")
    @Schema(description = "Imię", example = "Jan", required = true)
    private String firstName;

    @NotBlank(message = "Nazwisko jest wymagane")
    @Schema(description = "Nazwisko", example = "Kowalski", required = true)
    private String lastName;

    @NotBlank(message = "Email jest wymagany")
    @Email(message = "Nieprawidłowy format email")
    @Schema(description = "Email", example = "jan.kowalski@example.com", required = true)
    private String email;

    @NotBlank(message = "Telefon jest wymagany")
    @Pattern(regexp = "^[0-9]{9,15}$", message = "Telefon musi mieć 9-15 cyfr")
    @Schema(description = "Telefon", example = "123456789", required = true)
    private String phone;

    @NotBlank(message = "Adres jest wymagany")
    @Schema(description = "Adres", example = "ul. Kwiatowa 5, 00-001 Warszawa", required = true)
    private String address;
}