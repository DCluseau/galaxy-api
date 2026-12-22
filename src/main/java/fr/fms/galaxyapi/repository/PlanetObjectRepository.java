package fr.fms.galaxyapi.repository;

import fr.fms.galaxyapi.entities.PlanetObject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanetObjectRepository extends JpaRepository<PlanetObject, Long> {
}
