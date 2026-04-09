package com.example.sae_backend.sae.service;

import com.example.sae_backend.sae.dto.CreateSaeRequest;
import com.example.sae_backend.sae.dto.SaeGalleryItemResponse;
import com.example.sae_backend.sae.dto.SaeResponse;
import com.example.sae_backend.sae.model.SaeProject;
import com.example.sae_backend.sae.model.YearLevel;
import com.example.sae_backend.sae.repository.SaeProjectRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SaeService {

    private final SaeProjectRepository repository;
    private final SaeMapper mapper;

    public SaeService(SaeProjectRepository repository, SaeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<SaeResponse> findAll(YearLevel yearLevel, Integer semester, String sortBy, String direction) {
        return repository.findAll(buildSort(sortBy, direction)).stream()
                .filter(project -> yearLevel == null || project.getYearLevel() == yearLevel)
                .filter(project -> semester == null || project.getSemester().equals(semester))
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public SaeResponse findById(Long id) {
        return mapper.toResponse(findEntityById(id));
    }

    @Transactional(readOnly = true)
    public List<SaeResponse> findRanking() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "noteObtained")).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SaeGalleryItemResponse> findGallery() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "title")).stream()
                .flatMap(project -> project.getIllustrations().stream().map(illustration -> mapper.toGalleryItem(project, illustration)))
                .toList();
    }

    @Transactional
    public SaeResponse create(CreateSaeRequest request) {
        if (repository.existsByCodeIgnoreCase(request.code().trim())) {
            throw new IllegalArgumentException("Une SAE avec le code " + request.code() + " existe déjà.");
        }
        if (request.endDate().isBefore(request.startDate())) {
            throw new IllegalArgumentException("La date de fin doit être postérieure ou égale à la date de début.");
        }
        SaeProject project = mapper.toEntity(request);
        return mapper.toResponse(repository.save(project));
    }

    private SaeProject findEntityById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("SAE introuvable pour l'id " + id));
    }

    private Sort buildSort(String sortBy, String direction) {
        String property = switch (sortBy == null ? "createdAt" : sortBy) {
            case "title" -> "title";
            case "semester" -> "semester";
            case "yearLevel" -> "yearLevel";
            case "note" -> "noteObtained";
            case "startDate" -> "startDate";
            default -> "createdAt";
        };
        Sort.Direction sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        return Sort.by(sortDirection, property);
    }
}
