package fr.fms.galaxyapi.entities;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@NoArgsConstructor @AllArgsConstructor
@Getter @Setter
@ToString(exclude = "factions")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public abstract class CelestialObject {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @EqualsAndHashCode.Include
    private Long id;

    private String name;
    private String alias;
    private String description;
    @ColumnDefault("false")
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

    @ManyToOne(optional = true)
    private CelestialObject parent;

    @ManyToMany(mappedBy = "celestialObjects")
//    @Nullable
    private Set<Faction> factions = new HashSet<>();

    @OneToMany(mappedBy = "parent")
//    @Nullable
    private List<CelestialObject> childrenObjects;

    public CelestialObject(String name,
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
                           List<CelestialObject> childrenObjects
                           ) {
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
        this.parent = parent;
        this.factions = factions;
        this.childrenObjects = childrenObjects;
    }
}
