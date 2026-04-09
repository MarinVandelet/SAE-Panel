package com.example.sae_backend.sae.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record SaeIllustrationRequest(
        @NotBlank @Size(max = 120) String label,
        @NotBlank @Pattern(regexp = "https?://.+", message = "imageUrl doit être une URL http(s)") @Size(max = 500) String imageUrl
) {
}
