package fr.fms.galaxyapi.repository;

import fr.fms.galaxyapi.entities.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
