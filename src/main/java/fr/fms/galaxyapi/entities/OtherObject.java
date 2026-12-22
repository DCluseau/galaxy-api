package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class OtherObject extends IntraSystemObject {
    public OtherObject(int orbitalNumber, String explorationLevel, boolean stableOrbit, System system) {
        super(orbitalNumber, explorationLevel, stableOrbit, system);
    }
}
