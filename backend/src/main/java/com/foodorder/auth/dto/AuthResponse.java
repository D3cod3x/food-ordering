package com.foodorder.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Odpowiedź z tokenem JWT")
public class AuthResponse {

    @Schema(description = "Token JWT", example = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0dXNlciIsImlhdCI...")
    private String token;

    @Schema(description = "Typ tokenu", example = "Bearer")
    private String type = "Bearer";

    @Schema(description = "Nazwa użytkownika", example = "testuser")
    private String username;

    @Schema(description = "Email użytkownika", example = "test@example.com")
    private String email;

    @Schema(description = "Rola użytkownika", example = "USER")
    private String role;
}