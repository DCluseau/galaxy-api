package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import fr.fms.galaxyapi.entities.Icon;

import java.util.ArrayList;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class Type {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    @OneToMany
    private ArrayList<Icon> icons;

    @OneToMany
    private ArrayList<CelestialObject> celestialObjects;

    public Type(String name, ArrayList<Icon> icons, ArrayList<CelestialObject> celestialObjects) {
        this.name = name;
        this.icons = icons;
        this.celestialObjects = celestialObjects;
    }
}
