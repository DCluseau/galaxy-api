package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class StarObject extends IntraSystemObject {
    private String colors;
    private String age;
    private int mainObjectsNumber;
    private String habitableArea;

    public StarObject(int orbitalNumber, String explorationLevel, boolean stableOrbit, System system, String colors, String age, int mainObjectsNumber, String habitableArea) {
        super(orbitalNumber, explorationLevel, stableOrbit, system);
        this.colors = colors;
        this.age = age;
        this.mainObjectsNumber = mainObjectsNumber;
        this.habitableArea = habitableArea;
    }
}
