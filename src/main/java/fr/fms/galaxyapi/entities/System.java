package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class System extends CelestialObject {
    private Double coordinateX;
    private Double coordinateY;
    private String sector;

    public System(String name,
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
                  Double coordinateX,
                  Double coordinateY,
                  String sector) {
        super(name, alias, description, explored, discoveryDate, dimensions, gravitation, particularities, picture, project, type, parent, factions, childrenObjects);
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
        this.sector = sector;
    }
}
