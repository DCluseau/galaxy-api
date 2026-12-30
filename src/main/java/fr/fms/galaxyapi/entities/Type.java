package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class Type {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    @OneToMany
    private List<Icon> icons;

    @OneToMany
    private List<CelestialObject> celestialObjects;

    public Type(String name) {
        this.name = name;
    }
}
