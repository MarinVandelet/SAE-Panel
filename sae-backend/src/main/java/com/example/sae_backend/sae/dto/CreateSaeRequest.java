package com.example.sae_backend.sae.dto;

import com.example.sae_backend.sae.model.YearLevel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record CreateSaeRequest(
        @NotBlank @Size(max = 40) String code,
        @NotBlank @Size(max = 140) String title,
        @NotBlank @Size(max = 2000) String summary,
        @NotNull YearLevel yearLevel,
        @NotNull @Min(1) @Max(6) Integer semester,
        @NotNull LocalDate startDate,
        @NotNull LocalDate endDate,
        @NotNull @DecimalMin("0.00") @DecimalMax("20.00") BigDecimal noteObtained,
        @NotNull @DecimalMin("0.00") @DecimalMax("100.00") BigDecimal successRate,
        @NotBlank @Size(max = 120) String relatedUnit,
        @NotBlank @Pattern(regexp = "https?://.+", message = "saeSiteUrl doit être une URL http(s)") @Size(max = 500) String saeSiteUrl,
        @NotBlank @Pattern(regexp = "https?://.+", message = "productionUrl doit être une URL http(s)") @Size(max = 500) String productionUrl,
        @NotEmpty List<@NotBlank @Size(max = 120) String> competences,
        @NotEmpty List<@NotBlank @Size(max = 120) String> humanResources,
        @NotEmpty List<@Valid SaeAuthorRequest> authors,
        @NotEmpty List<@Valid SaeIllustrationRequest> illustrations
) {
}
