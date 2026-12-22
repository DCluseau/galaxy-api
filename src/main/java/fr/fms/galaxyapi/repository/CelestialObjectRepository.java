package fr.fms.galaxyapi.repository;

import fr.fms.galaxyapi.entities.CelestialObject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CelestialObjectRepository extends JpaRepository<CelestialObject, Long> {
}
