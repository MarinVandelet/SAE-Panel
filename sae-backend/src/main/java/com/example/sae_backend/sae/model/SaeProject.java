package com.example.sae_backend.sae.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sae_projects")
@Getter
@Setter
@NoArgsConstructor
public class SaeProject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 40)
    private String code;

    @Column(nullable = false, length = 140)
    private String title;

    @Column(nullable = false, length = 2000)
    private String summary;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private YearLevel yearLevel;

    @Column(nullable = false)
    private Integer semester;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal noteObtained;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal successRate;

    @Column(nullable = false, length = 120)
    private String relatedUnit;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false, length = 500)
    private String saeSiteUrl;

    @Column(nullable = false, length = 500)
    private String productionUrl;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "sae_project_competences", joinColumns = @JoinColumn(name = "sae_project_id"))
    @Column(name = "competence", nullable = false, length = 120)
    @OrderColumn(name = "competence_order")
    private List<String> competences = new ArrayList<>();

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "sae_project_human_resources", joinColumns = @JoinColumn(name = "sae_project_id"))
    @Column(name = "human_resource", nullable = false, length = 120)
    @OrderColumn(name = "human_resource_order")
    private List<String> humanResources = new ArrayList<>();

    @OneToMany(mappedBy = "saeProject", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<SaeAuthor> authors = new ArrayList<>();

    @OneToMany(mappedBy = "saeProject", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<SaeIllustration> illustrations = new ArrayList<>();

    @Column(nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @PrePersist
    void onCreate() {
        if (createdAt == null) {
            createdAt = OffsetDateTime.now();
        }
    }

    public void setAuthors(List<SaeAuthor> authors) {
        this.authors.clear();
        if (authors == null) {
            return;
        }
        authors.forEach(this::addAuthor);
    }

    public void setIllustrations(List<SaeIllustration> illustrations) {
        this.illustrations.clear();
        if (illustrations == null) {
            return;
        }
        illustrations.forEach(this::addIllustration);
    }

    public void addAuthor(SaeAuthor author) {
        author.setSaeProject(this);
        this.authors.add(author);
    }

    public void addIllustration(SaeIllustration illustration) {
        illustration.setSaeProject(this);
        this.illustrations.add(illustration);
    }
}
