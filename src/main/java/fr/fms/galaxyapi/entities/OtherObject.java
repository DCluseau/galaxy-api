package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class OtherObject extends IntraSystemObject {

    public OtherObject(int orbitalNumber, String explorationLevel, boolean stableOrbit){
        super(orbitalNumber, explorationLevel, stableOrbit);
    }
}
