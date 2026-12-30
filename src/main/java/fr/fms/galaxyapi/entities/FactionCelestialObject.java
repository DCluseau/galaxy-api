package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;

@NoArgsConstructor @AllArgsConstructor @Data @ToString
@Embeddable
public class FactionCelestialObject implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(optional = true)
    Faction faction;

    @ManyToOne(optional = true)
    CelestialObject celestialObject;

    public FactionCelestialObject(Faction faction, CelestialObject celestialObject){
        this.faction = faction;
        this.celestialObject = celestialObject;
    }
}
