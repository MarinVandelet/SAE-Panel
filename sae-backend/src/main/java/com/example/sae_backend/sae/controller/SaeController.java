package com.example.sae_backend.sae.controller;

import com.example.sae_backend.sae.dto.CreateSaeRequest;
import com.example.sae_backend.sae.dto.SaeGalleryItemResponse;
import com.example.sae_backend.sae.dto.SaeResponse;
import com.example.sae_backend.sae.model.YearLevel;
import com.example.sae_backend.sae.service.SaeService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/saes")
public class SaeController {

    private final SaeService saeService;

    public SaeController(SaeService saeService) {
        this.saeService = saeService;
    }

    @GetMapping
    public List<SaeResponse> getAll(
            @RequestParam(required = false) YearLevel yearLevel,
            @RequestParam(required = false) Integer semester,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ) {
        return saeService.findAll(yearLevel, semester, sortBy, direction);
    }

    @GetMapping("/{id}")
    public SaeResponse getById(@PathVariable Long id) {
        return saeService.findById(id);
    }

    @GetMapping("/ranking")
    public List<SaeResponse> getRanking() {
        return saeService.findRanking();
    }

    @GetMapping("/gallery")
    public List<SaeGalleryItemResponse> getGallery() {
        return saeService.findGallery();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SaeResponse create(@Valid @RequestBody CreateSaeRequest request) {
        return saeService.create(request);
    }
}
