package fr.fms.galaxyapi.repository;

import fr.fms.galaxyapi.entities.StarObject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StarObjectRepository extends JpaRepository<StarObject,Long> {
}
