package com.example.sae_backend.sae.config;

import com.example.sae_backend.sae.model.SaeAuthor;
import com.example.sae_backend.sae.model.SaeIllustration;
import com.example.sae_backend.sae.model.SaeProject;
import com.example.sae_backend.sae.model.YearLevel;
import com.example.sae_backend.sae.repository.SaeProjectRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SaeDataInitializer {

    @Bean
    CommandLineRunner seedSaeProjects(SaeProjectRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }

            repository.saveAll(List.of(
                    buildProject(
                            "SAE101",
                            "Nova Board",
                            "Tableau de bord mobile pour consulter rapidement l'historique des SAE, les notes et les informations essentielles.",
                            YearLevel.MMI2,
                            1,
                            new BigDecimal("11.90"),
                            new BigDecimal("68.00"),
                            "UE Fondamentaux web",
                            LocalDate.of(2024, 9, 9),
                            LocalDate.of(2024, 11, 22),
                            "https://sae-explorer.demo/nova-board",
                            "https://git.example/nova-board",
                            List.of("Structuration de contenu", "UI mobile", "Consommation d'API"),
                            List.of("Developpeur mobile", "Referent tests"),
                            List.of(
                                    author("Luca", "Mariani", "MMI2-A1"),
                                    author("Zoe", "Rivault", "MMI2-A1")
                            ),
                            List.of(
                                    illustration("Vue d'ensemble", "https://images.unsplash.com/photo-1498050108023-c5249f4df085"),
                                    illustration("Fiche detail", "https://images.unsplash.com/photo-1522542550221-31fd19575a2d")
                            )
                    ),
                    buildProject(
                            "SAE102",
                            "Signal Flow",
                            "Prototype de consultation des projets avec cartes, filtres par semestre et tri par note.",
                            YearLevel.MMI2,
                            1,
                            new BigDecimal("12.70"),
                            new BigDecimal("72.00"),
                            "UE Culture numerique",
                            LocalDate.of(2024, 9, 16),
                            LocalDate.of(2024, 12, 3),
                            "https://sae-explorer.demo/signal-flow",
                            "https://git.example/signal-flow",
                            List.of("Navigation mobile", "Documentation", "Tri de donnees"),
                            List.of("Designer UI", "Integrateur", "Product owner"),
                            List.of(
                                    author("Nils", "Chevalier", "MMI2-A2"),
                                    author("Emma", "Rochet", "MMI2-A2"),
                                    author("Yanis", "Delforge", "MMI2-A2")
                            ),
                            List.of(
                                    illustration("Ecran accueil", "https://images.unsplash.com/photo-1460925895917-afdab827c52f"),
                                    illustration("Tri par note", "https://images.unsplash.com/photo-1516321318423-f06f85e504b3")
                            )
                    ),
                    buildProject(
                            "SAE201",
                            "Echo Archive",
                            "Outil de consultation des SAE MMI2 avec archivage des informations essentielles, auteurs, liens et ressources associees.",
                            YearLevel.MMI2,
                            3,
                            new BigDecimal("13.40"),
                            new BigDecimal("80.00"),
                            "UE Production interactive",
                            LocalDate.of(2025, 2, 3),
                            LocalDate.of(2025, 5, 22),
                            "https://sae-explorer.demo/echo-archive",
                            "https://git.example/echo-archive",
                            List.of("Gestion de contenus", "Archivage de projets", "Navigation mobile"),
                            List.of("Developpeur full stack", "Responsable contenu"),
                            List.of(
                                    author("Lina", "Perrot", "MMI2-B1"),
                                    author("Tiago", "Morvan", "MMI2-B1")
                            ),
                            List.of(
                                    illustration("Archives recentes", "https://images.unsplash.com/photo-1516321318423-f06f85e504b3")
                            )
                    ),
                    buildProject(
                            "SAE202",
                            "Pixel Shelf",
                            "Galerie des projets MMI2 et MMI3 avec filtres visuels pour les illustrations, liens et fiches detaillees.",
                            YearLevel.MMI2,
                            4,
                            new BigDecimal("12.95"),
                            new BigDecimal("71.00"),
                            "UE Design d'experience",
                            LocalDate.of(2025, 3, 11),
                            LocalDate.of(2025, 6, 6),
                            "https://sae-explorer.demo/pixel-shelf",
                            "https://git.example/pixel-shelf",
                            List.of("Galerie media", "Design systeme", "Consommation d'API"),
                            List.of("Designer UI", "Integrateur mobile", "Responsable qualite"),
                            List.of(
                                    author("Nino", "Salvetti", "MMI2-B2"),
                                    author("Alya", "Cormier", "MMI2-B2"),
                                    author("Marek", "Dorin", "MMI2-B2")
                            ),
                            List.of(
                                    illustration("Grille galerie", "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee"),
                                    illustration("Fiche projet", "https://images.unsplash.com/photo-1515879218367-8466d910aaa4")
                            )
                    ),
                    buildProject(
                            "SAE203",
                            "Quartz Index",
                            "Moteur de recherche interne pour retrouver une SAE par code, auteur, annee et competence.",
                            YearLevel.MMI2,
                            3,
                            new BigDecimal("14.10"),
                            new BigDecimal("82.00"),
                            "UE Developpement web",
                            LocalDate.of(2025, 1, 27),
                            LocalDate.of(2025, 5, 14),
                            "https://sae-explorer.demo/quartz-index",
                            "https://git.example/quartz-index",
                            List.of("Recherche de donnees", "API REST", "UX de consultation"),
                            List.of("Developpeur backend", "Responsable UX", "Referent accessibilite"),
                            List.of(
                                    author("Mila", "Cadenet", "MMI2-B3"),
                                    author("Kael", "Fioran", "MMI2-B3")
                            ),
                            List.of(
                                    illustration("Recherche rapide", "https://images.unsplash.com/photo-1496171367470-9ed9a91ea931"),
                                    illustration("Resultats filtres", "https://images.unsplash.com/photo-1516321165247-4aa89a48be28")
                            )
                    ),
                    buildProject(
                            "SAE204",
                            "Lumen Cards",
                            "Application mobile de fiches SAE avec visuels, ressources humaines et classement par resultat.",
                            YearLevel.MMI2,
                            4,
                            new BigDecimal("15.20"),
                            new BigDecimal("84.00"),
                            "UE Audiovisuel interactif",
                            LocalDate.of(2025, 3, 3),
                            LocalDate.of(2025, 6, 12),
                            "https://sae-explorer.demo/lumen-cards",
                            "https://git.example/lumen-cards",
                            List.of("Presentation de contenu", "Composants mobiles", "Qualite logicielle"),
                            List.of("Developpeur mobile", "Designer UI", "Scrum master"),
                            List.of(
                                    author("Jade", "Meryn", "MMI2-B4"),
                                    author("Leo", "Tavernier", "MMI2-B4"),
                                    author("Nora", "Belsac", "MMI2-B4")
                            ),
                            List.of(
                                    illustration("Cartes SAE", "https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c"),
                                    illustration("Vue classement", "https://images.unsplash.com/photo-1551288049-bebda4e38f71")
                            )
                    ),
                    buildProject(
                            "SAE301",
                            "Orbit Room",
                            "Espace de consultation collaborative pour visualiser les SAE MMI3 par semestre et groupe de travail.",
                            YearLevel.MMI3,
                            5,
                            new BigDecimal("13.85"),
                            new BigDecimal("79.00"),
                            "UE Strategie de projet",
                            LocalDate.of(2025, 9, 8),
                            LocalDate.of(2025, 11, 28),
                            "https://sae-explorer.demo/orbit-room",
                            "https://git.example/orbit-room",
                            List.of("Collaboration", "Organisation de contenu", "Dashboard mobile"),
                            List.of("Chef de projet", "Developpeur frontend"),
                            List.of(
                                    author("Tess", "Auriac", "MMI3-G1"),
                                    author("Rayan", "Solberg", "MMI3-G1")
                            ),
                            List.of(
                                    illustration("Vue groupe", "https://images.unsplash.com/photo-1522202176988-66273c2fd55f"),
                                    illustration("Filtre semestre", "https://images.unsplash.com/photo-1516321497487-e288fb19713f")
                            )
                    ),
                    buildProject(
                            "SAE302",
                            "Cascade Hub",
                            "Consultation d'historique SAE avec navigation par promotions et mise en avant des meilleures notes.",
                            YearLevel.MMI3,
                            5,
                            new BigDecimal("15.80"),
                            new BigDecimal("87.50"),
                            "UE Pilotage de produit",
                            LocalDate.of(2025, 9, 15),
                            LocalDate.of(2025, 12, 12),
                            "https://sae-explorer.demo/cascade-hub",
                            "https://git.example/cascade-hub",
                            List.of("Classement de donnees", "API REST", "Visualisation"),
                            List.of("Developpeur backend", "Data referent", "Responsable tests"),
                            List.of(
                                    author("Mina", "Ortega", "MMI3-G2"),
                                    author("Soren", "Bellamy", "MMI3-G2"),
                                    author("Lya", "Cortes", "MMI3-G2")
                            ),
                            List.of(
                                    illustration("Podium SAE", "https://images.unsplash.com/photo-1552664730-d307ca884978"),
                                    illustration("Resume promotion", "https://images.unsplash.com/photo-1454165804606-c3d57bc86b40")
                            )
                    ),
                    buildProject(
                            "SAE303",
                            "Nebula Notes",
                            "Solution documentaire pour retrouver les SAE par annee, semestre, note et competences, avec une interface de lecture rapide.",
                            YearLevel.MMI3,
                            3,
                            new BigDecimal("14.60"),
                            new BigDecimal("78.50"),
                            "UE Culture numerique",
                            LocalDate.of(2025, 2, 7),
                            LocalDate.of(2025, 5, 28),
                            "https://sae-explorer.demo/nebula-notes",
                            "https://git.example/nebula-notes",
                            List.of("Architecture d'API", "Documentation de projet", "React Native"),
                            List.of("Designer UI", "Developpeur frontend", "Referent contenu"),
                            List.of(
                                    author("Sacha", "Lemire", "MMI3-G3"),
                                    author("Yuna", "Belrose", "MMI3-G3")
                            ),
                            List.of(
                                    illustration("Liste des SAE", "https://images.unsplash.com/photo-1460925895917-afdab827c52f"),
                                    illustration("Carte resume", "https://images.unsplash.com/photo-1522542550221-31fd19575a2d")
                            )
                    ),
                    buildProject(
                            "SAE304",
                            "Delta Scope",
                            "Application de suivi des SAE avec lecture des fiches detaillees, URLs de production et ressources humaines.",
                            YearLevel.MMI3,
                            4,
                            new BigDecimal("14.95"),
                            new BigDecimal("81.50"),
                            "UE UX avancee",
                            LocalDate.of(2025, 3, 10),
                            LocalDate.of(2025, 6, 4),
                            "https://sae-explorer.demo/delta-scope",
                            "https://git.example/delta-scope",
                            List.of("Modelisation des donnees", "Presentation mobile", "Tests"),
                            List.of("Developpeur full stack", "UX researcher"),
                            List.of(
                                    author("Eli", "Navarro", "MMI3-G4"),
                                    author("Clara", "Moncel", "MMI3-G4")
                            ),
                            List.of(
                                    illustration("Fiche detaillee", "https://images.unsplash.com/photo-1516321318423-f06f85e504b3"),
                                    illustration("Historique complet", "https://images.unsplash.com/photo-1454165804606-c3d57bc86b40")
                            )
                    ),
                    buildProject(
                            "SAE401",
                            "Prism Lane",
                            "Galerie intelligente des SAE avec apercus visuels, filtres de competences et navigation par UE.",
                            YearLevel.MMI3,
                            5,
                            new BigDecimal("16.10"),
                            new BigDecimal("89.00"),
                            "UE Creation numerique",
                            LocalDate.of(2025, 9, 5),
                            LocalDate.of(2025, 12, 16),
                            "https://sae-explorer.demo/prism-lane",
                            "https://git.example/prism-lane",
                            List.of("Galerie media", "Animation d'interface", "Filtrage"),
                            List.of("Motion designer", "Developpeur frontend", "Referent contenu"),
                            List.of(
                                    author("Mael", "Rosen", "MMI3-G5"),
                                    author("Livia", "Perrin", "MMI3-G5"),
                                    author("Nae", "Venturi", "MMI3-G5")
                            ),
                            List.of(
                                    illustration("Mur visuel", "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee"),
                                    illustration("Filtre par competence", "https://images.unsplash.com/photo-1519389950473-47ba0277781c")
                            )
                    ),
                    buildProject(
                            "SAE402",
                            "Vector Nest",
                            "Back-office mobile pour ajouter une nouvelle SAE, completer ses champs et controler la coherence des donnees.",
                            YearLevel.MMI3,
                            6,
                            new BigDecimal("15.45"),
                            new BigDecimal("85.50"),
                            "UE Ingenierie logicielle",
                            LocalDate.of(2026, 1, 12),
                            LocalDate.of(2026, 3, 27),
                            "https://sae-explorer.demo/vector-nest",
                            "https://git.example/vector-nest",
                            List.of("Formulaires avances", "Validation", "Persistance"),
                            List.of("Developpeur backend", "QA", "Product owner"),
                            List.of(
                                    author("Elio", "Baranes", "MMI3-G6"),
                                    author("Maya", "Ravel", "MMI3-G6")
                            ),
                            List.of(
                                    illustration("Creation SAE", "https://images.unsplash.com/photo-1551288049-bebda4e38f71"),
                                    illustration("Controle des champs", "https://images.unsplash.com/photo-1498050108023-c5249f4df085")
                            )
                    ),
                    buildProject(
                            "SAE501",
                            "Atlas SAE",
                            "Application mobile pour centraliser les SAE MMI3, suivre leurs informations et consulter les projets realises.",
                            YearLevel.MMI3,
                            5,
                            new BigDecimal("16.80"),
                            new BigDecimal("86.00"),
                            "UE Developpement mobile",
                            LocalDate.of(2025, 9, 12),
                            LocalDate.of(2025, 12, 19),
                            "https://sae-explorer.demo/atlas-sae",
                            "https://git.example/atlas-sae",
                            List.of("Developpement mobile", "API REST", "Organisation de contenu"),
                            List.of("Developpeur backend", "Developpeur mobile", "Responsable recette"),
                            List.of(
                                    author("Noa", "Valenti", "MMI3-G7"),
                                    author("Mila", "Roussek", "MMI3-G7"),
                                    author("Eden", "Karami", "MMI3-G7")
                            ),
                            List.of(
                                    illustration("Tableau de bord", "https://images.unsplash.com/photo-1516321318423-f06f85e504b3"),
                                    illustration("Vue detaillee", "https://images.unsplash.com/photo-1498050108023-c5249f4df085")
                            )
                    ),
                    buildProject(
                            "SAE502",
                            "Aster Grid",
                            "Explorateur de SAE avec classement dynamique, pages detaillees et liens vers les productions et maquettes.",
                            YearLevel.MMI3,
                            6,
                            new BigDecimal("16.35"),
                            new BigDecimal("91.00"),
                            "UE Plateformes mobiles",
                            LocalDate.of(2026, 1, 19),
                            LocalDate.of(2026, 4, 2),
                            "https://sae-explorer.demo/aster-grid",
                            "https://git.example/aster-grid",
                            List.of("Classement", "Navigation detaillee", "Architecture mobile"),
                            List.of("Lead mobile", "Developpeur backend", "Responsable design"),
                            List.of(
                                    author("Sana", "Delcourt", "MMI3-G8"),
                                    author("Axel", "Mirel", "MMI3-G8"),
                                    author("Ines", "Farel", "MMI3-G8")
                            ),
                            List.of(
                                    illustration("Top des SAE", "https://images.unsplash.com/photo-1552664730-d307ca884978"),
                                    illustration("Page projet", "https://images.unsplash.com/photo-1460925895917-afdab827c52f")
                            )
                    )
            ));
        };
    }

    private SaeProject buildProject(
            String code,
            String title,
            String summary,
            YearLevel yearLevel,
            int semester,
            BigDecimal note,
            BigDecimal successRate,
            String relatedUnit,
            LocalDate startDate,
            LocalDate endDate,
            String saeSiteUrl,
            String productionUrl,
            List<String> competences,
            List<String> humanResources,
            List<SaeAuthor> authors,
            List<SaeIllustration> illustrations
    ) {
        SaeProject project = new SaeProject();
        project.setCode(code);
        project.setTitle(title);
        project.setSummary(summary);
        project.setYearLevel(yearLevel);
        project.setSemester(semester);
        project.setNoteObtained(note);
        project.setSuccessRate(successRate);
        project.setRelatedUnit(relatedUnit);
        project.setStartDate(startDate);
        project.setEndDate(endDate);
        project.setSaeSiteUrl(saeSiteUrl);
        project.setProductionUrl(productionUrl);
        project.setCompetences(competences);
        project.setHumanResources(humanResources);
        project.setAuthors(authors);
        project.setIllustrations(illustrations);
        return project;
    }

    private SaeAuthor author(String firstName, String lastName, String groupName) {
        SaeAuthor author = new SaeAuthor();
        author.setFirstName(firstName);
        author.setLastName(lastName);
        author.setGroupName(groupName);
        return author;
    }

    private SaeIllustration illustration(String label, String imageUrl) {
        SaeIllustration illustration = new SaeIllustration();
        illustration.setLabel(label);
        illustration.setImageUrl(imageUrl);
        return illustration;
    }
}
