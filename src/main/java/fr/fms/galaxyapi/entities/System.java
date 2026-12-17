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
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Double coordinateX;
    private Double coordinateY;
    private String sector;
    
}
