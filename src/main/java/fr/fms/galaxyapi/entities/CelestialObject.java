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
public abstract class CelestialObject {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String alias;
    private String description;
    private boolean explored;
    private String discoveryDate;
    private String dimensions;
    private String gravitation;
    private String particularities;
    private String picture;

    @ManyToOne
    private Project project;

    @ManyToOne
    private Type type;

    @ManyToMany(mappedBy = "celestialObjects")
    private ArrayList<Faction> factions;

    @OneToMany
    private ArrayList<CelestialObject> childrenObjects;

    public CelestialObject(String name, String alias, String description, boolean explored, String discoveryDate, String dimensions, String gravitation, String particularities, String picture, Project project, Type type, ArrayList<Faction> factions, ArrayList<CelestialObject> childrenObjects) {
        this.name = name;
        this.alias = alias;
        this.description = description;
        this.explored = explored;
        this.discoveryDate = discoveryDate;
        this.dimensions = dimensions;
        this.gravitation = gravitation;
        this.particularities = particularities;
        this.picture = picture;
        this.project = project;
        this.type = type;
        this.factions = factions;
        this.childrenObjects = childrenObjects;
    }
}
