package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class System extends CelestialObject {
    private Double coordinateX;
    private Double coordinateY;
    private String sector;

    public System(String name, String alias, String description, boolean explored, String discoveryDate, String dimensions, String gravitation, String particularities, String picture, Project project, Type type, ArrayList<Faction> factions, ArrayList<CelestialObject> childrenObjects, Double coordinateX, Double coordinateY, String sector) {
        super(name, alias, description, explored, discoveryDate, dimensions, gravitation, particularities, picture,project, type, factions, childrenObjects);
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
        this.sector = sector;
    }
}
