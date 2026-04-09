package com.example.sae_backend.sae.service;

import com.example.sae_backend.sae.dto.CreateSaeRequest;
import com.example.sae_backend.sae.dto.SaeAuthorRequest;
import com.example.sae_backend.sae.dto.SaeAuthorResponse;
import com.example.sae_backend.sae.dto.SaeGalleryItemResponse;
import com.example.sae_backend.sae.dto.SaeIllustrationRequest;
import com.example.sae_backend.sae.dto.SaeIllustrationResponse;
import com.example.sae_backend.sae.dto.SaeResponse;
import com.example.sae_backend.sae.model.SaeAuthor;
import com.example.sae_backend.sae.model.SaeIllustration;
import com.example.sae_backend.sae.model.SaeProject;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class SaeMapper {

    public SaeProject toEntity(CreateSaeRequest request) {
        SaeProject project = new SaeProject();
        project.setCode(request.code().trim());
        project.setTitle(request.title().trim());
        project.setSummary(request.summary().trim());
        project.setYearLevel(request.yearLevel());
        project.setSemester(request.semester());
        project.setStartDate(request.startDate());
        project.setEndDate(request.endDate());
        project.setNoteObtained(request.noteObtained());
        project.setSuccessRate(request.successRate());
        project.setRelatedUnit(request.relatedUnit().trim());
        project.setSaeSiteUrl(request.saeSiteUrl().trim());
        project.setProductionUrl(request.productionUrl().trim());
        project.setCompetences(request.competences().stream().map(String::trim).toList());
        project.setHumanResources(request.humanResources().stream().map(String::trim).toList());
        project.setAuthors(request.authors().stream().map(this::toAuthorEntity).toList());
        project.setIllustrations(request.illustrations().stream().map(this::toIllustrationEntity).toList());
        return project;
    }

    public SaeResponse toResponse(SaeProject project) {
        return new SaeResponse(
                project.getId(),
                project.getCode(),
                project.getTitle(),
                project.getSummary(),
                project.getYearLevel(),
                project.getSemester(),
                project.getNoteObtained(),
                project.getSuccessRate(),
                project.getRelatedUnit(),
                project.getStartDate(),
                project.getEndDate(),
                project.getSaeSiteUrl(),
                project.getProductionUrl(),
                List.copyOf(project.getCompetences()),
                List.copyOf(project.getHumanResources()),
                project.getAuthors().stream().map(this::toAuthorResponse).toList(),
                project.getIllustrations().stream().map(this::toIllustrationResponse).toList(),
                project.getCreatedAt()
        );
    }

    public SaeGalleryItemResponse toGalleryItem(SaeProject project, SaeIllustration illustration) {
        return new SaeGalleryItemResponse(
                illustration.getId(),
                project.getId(),
                project.getCode(),
                project.getTitle(),
                illustration.getLabel(),
                illustration.getImageUrl()
        );
    }

    private SaeAuthor toAuthorEntity(SaeAuthorRequest request) {
        SaeAuthor author = new SaeAuthor();
        author.setFirstName(request.firstName().trim());
        author.setLastName(request.lastName().trim());
        author.setGroupName(request.groupName().trim());
        return author;
    }

    private SaeIllustration toIllustrationEntity(SaeIllustrationRequest request) {
        SaeIllustration illustration = new SaeIllustration();
        illustration.setLabel(request.label().trim());
        illustration.setImageUrl(request.imageUrl().trim());
        return illustration;
    }

    private SaeAuthorResponse toAuthorResponse(SaeAuthor author) {
        return new SaeAuthorResponse(
                author.getId(),
                author.getFirstName(),
                author.getLastName(),
                author.getGroupName()
        );
    }

    private SaeIllustrationResponse toIllustrationResponse(SaeIllustration illustration) {
        return new SaeIllustrationResponse(
                illustration.getId(),
                illustration.getLabel(),
                illustration.getImageUrl()
        );
    }
}
