package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;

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

    public IntraSystemObject(int orbitalNumber, String explorationLevel, boolean stableOrbit, System system) {
        this.orbitalNumber = orbitalNumber;
        this.explorationLevel = explorationLevel;
        this.stableOrbit = stableOrbit;
        this.system = system;
    }

}
