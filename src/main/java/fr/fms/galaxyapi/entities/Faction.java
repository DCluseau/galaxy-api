package fr.fms.galaxyapi.entities;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor @AllArgsConstructor
@Getter @Setter
@ToString(exclude = "celestialObjects")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Faction {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @EqualsAndHashCode.Include
    private Long id;

    private String name;
    private String description;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "faction_celestial_object",
        joinColumns = @JoinColumn(name = "faction_id"),
        inverseJoinColumns = @JoinColumn(name = "celestial_object_id")
    )
//    @Nullable
    private Set<CelestialObject> celestialObjects = new HashSet<>();

    public Faction(String name, String description, @org.jspecify.annotations.Nullable Set<CelestialObject> celestialObjects) {
        this.name = name;
        this.description = description;
        this.celestialObjects = celestialObjects;
    }
}
