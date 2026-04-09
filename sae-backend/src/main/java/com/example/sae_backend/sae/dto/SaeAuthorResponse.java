package com.example.sae_backend.sae.dto;

public record SaeAuthorResponse(
        Long id,
        String firstName,
        String lastName,
        String groupName
) {
}
