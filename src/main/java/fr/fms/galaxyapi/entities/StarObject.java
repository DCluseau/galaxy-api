package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class StarObject extends IntraSystemObject {
    private String colors;
    private String age;
    @ColumnDefault("0")
    private int mainObjectsNumber;
    private String habitableArea;

    public StarObject(int orbitalNumber, String explorationLevel, boolean stableOrbit, String colors, String age, int mainObjectsNumber, String habitableArea) {
        super(orbitalNumber, explorationLevel, stableOrbit);
        this.colors = colors;
        this.age = age;
        this.mainObjectsNumber = mainObjectsNumber;
        this.habitableArea = habitableArea;
    }
}
