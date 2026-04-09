package com.example.sae_backend.sae.repository;

import com.example.sae_backend.sae.model.SaeProject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaeProjectRepository extends JpaRepository<SaeProject, Long> {

    boolean existsByCodeIgnoreCase(String code);
}
