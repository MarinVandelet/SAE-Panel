package com.example.sae_backend.sae;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import com.example.sae_backend.sae.dto.CreateSaeRequest;
import com.example.sae_backend.sae.dto.SaeAuthorRequest;
import com.example.sae_backend.sae.dto.SaeIllustrationRequest;
import com.example.sae_backend.sae.dto.SaeResponse;
import com.example.sae_backend.sae.model.YearLevel;
import com.example.sae_backend.sae.repository.SaeProjectRepository;
import com.example.sae_backend.sae.service.SaeService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SaeServiceIntegrationTest {

    @Autowired
    private SaeService saeService;

    @Autowired
    private SaeProjectRepository repository;

    @Test
    void shouldLoadSeededData() {
        List<SaeResponse> saes = saeService.findAll(null, null, "createdAt", "desc");

        assertEquals(14, saes.size());
    }

    @Test
    void shouldFilterByYearLevel() {
        List<SaeResponse> saes = saeService.findAll(YearLevel.MMI2, null, "createdAt", "desc");

        assertEquals(6, saes.size());
        assertEquals(YearLevel.MMI2, saes.get(0).yearLevel());
    }

    @Test
    void shouldCreateNewSaeProject() {
        SaeResponse created = saeService.create(new CreateSaeRequest(
                "SAE999",
                "API Portfolio",
                "Historisation d'une nouvelle SAE pour l'application mobile.",
                YearLevel.MMI3,
                6,
                LocalDate.of(2026, 1, 10),
                LocalDate.of(2026, 3, 15),
                new BigDecimal("16.40"),
                new BigDecimal("88.00"),
                "UE Pilotage de projet",
                "https://mmi-meaux.example/sae999",
                "https://github.com/mmi3/api-portfolio",
                List.of("API REST", "Documentation"),
                List.of("Developpeur backend", "Product owner"),
                List.of(new SaeAuthorRequest("Yanis", "Buhot", "MMI3-G2")),
                List.of(new SaeIllustrationRequest("Mockup principal", "https://images.unsplash.com/photo-1516321497487-e288fb19713f"))
        ));

        assertEquals("SAE999", created.code());
        assertFalse(repository.findById(created.id()).isEmpty());
    }

    @Test
    void shouldReturnRankingOrderedByNoteDescending() {
        List<SaeResponse> ranking = saeService.findRanking();

        assertEquals(new BigDecimal("16.80"), ranking.get(0).noteObtained());
        assertEquals(new BigDecimal("16.35"), ranking.get(1).noteObtained());
    }
}
