package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import fr.fms.galaxyapi.entities.Project;

import java.util.ArrayList;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class Faction {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String description;

    @ManyToMany
    @JoinTable(
            name = "factions_celestial_object",
            joinColumns = @JoinColumn(name = "faction_id"),
            inverseJoinColumns = @JoinColumn(name = "celestial_object_id")
    )
    private ArrayList<CelestialObject> celestialObjects;

    public Faction(String name, String description, ArrayList<CelestialObject> celestialObjects) {
        this.name = name;
        this.description = description;
        this.celestialObjects = celestialObjects;
    }
}
