package com.example.sae_backend.sae.dto;

import com.example.sae_backend.sae.model.YearLevel;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

public record SaeResponse(
        Long id,
        String code,
        String title,
        String summary,
        YearLevel yearLevel,
        Integer semester,
        BigDecimal noteObtained,
        BigDecimal successRate,
        String relatedUnit,
        LocalDate startDate,
        LocalDate endDate,
        String saeSiteUrl,
        String productionUrl,
        List<String> competences,
        List<String> humanResources,
        List<SaeAuthorResponse> authors,
        List<SaeIllustrationResponse> illustrations,
        OffsetDateTime createdAt
) {
}
