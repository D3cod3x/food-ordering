package com.foodorder.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request logowania")
public class LoginRequest {

    @NotBlank(message = "Username jest wymagany")
    @Schema(description = "Nazwa użytkownika", example = "testuser", required = true)
    private String username;

    @NotBlank(message = "Hasło jest wymagane")
    @Schema(description = "Hasło", example = "password123", required = true)
    private String password;
}