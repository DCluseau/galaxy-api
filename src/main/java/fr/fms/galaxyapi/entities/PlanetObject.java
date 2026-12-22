package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class PlanetObject extends IntraSystemObject {
    private String dayLength;
    private String yearLength;
    private String atmosphericComposition;
    private String surfaceComposition;
    private String pressure;
    private boolean breathable;
    private String climateTypes;
    private String seasons;
    private String biomes;
    private String averageTemperature;
    private String extremeEvents;
    private boolean presenceOfLife;

    public PlanetObject(int orbitalNumber, String explorationLevel, boolean stableOrbit, System system, String dayLength, String yearLength, String atmosphericComposition, String surfaceComposition, String pressure, boolean breathable, String climateTypes, String seasons, String biomes, String averageTemperature, String extremeEvents, boolean presenceOfLife){
        super(orbitalNumber, explorationLevel, stableOrbit, system);
        this.dayLength = dayLength;
        this.yearLength = yearLength;
        this.atmosphericComposition = atmosphericComposition;
        this.surfaceComposition = surfaceComposition;
        this.pressure = pressure;
        this.breathable = breathable;
        this.climateTypes = climateTypes;
        this.seasons = seasons;
        this.biomes = biomes;
        this.averageTemperature = averageTemperature;
        this.extremeEvents = extremeEvents;
        this.presenceOfLife = presenceOfLife;
    }
}
