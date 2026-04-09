package com.example.sae_backend.sae.dto;

public record SaeGalleryItemResponse(
        Long illustrationId,
        Long saeId,
        String saeCode,
        String saeTitle,
        String label,
        String imageUrl
) {
}
