package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public abstract class IntraSystemObject extends CelestialObject {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private int orbitalNumber;
    private String explorationLevel;
    private boolean stableOrbit;

    @ManyToOne
    private System system;

    public IntraSystemObject(
            String name,
                           String alias,
                           String description,
                           boolean explored,
                           String discoveryDate,
                           String dimensions,
                           String gravitation,
                           String particularities,
                           String picture,
                           Project project,
                           Type type,
                           CelestialObject parent,
                           Set<Faction> factions,
                           List<CelestialObject> childrenObjects,
            int orbitalNumber, String explorationLevel, boolean stableOrbit) {
        this.orbitalNumber = orbitalNumber;
        this.explorationLevel = explorationLevel;
        this.stableOrbit = stableOrbit;
    }
}
