package fr.fms.galaxyapi.repository;

import fr.fms.galaxyapi.entities.Faction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FactionRepository extends JpaRepository<Faction, Long> {
}
