package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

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

    @ManyToOne
    private CelestialObject parent;

    @ManyToMany(mappedBy = "celestialObjects")
    private List<Faction> factions;

    @OneToMany(mappedBy = "parent")
    private List<CelestialObject> childrenObjects;

    public CelestialObject(String name, String alias, String description, boolean explored, String discoveryDate, String dimensions, String gravitation, String particularities, String picture) {
        this.name = name;
        this.alias = alias;
        this.description = description;
        this.explored = explored;
        this.discoveryDate = discoveryDate;
        this.dimensions = dimensions;
        this.gravitation = gravitation;
        this.particularities = particularities;
        this.picture = picture;
    }
}
