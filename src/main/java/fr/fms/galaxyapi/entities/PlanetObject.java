package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class PlanetObject extends IntraSystemObject {
    private String dayLength;
    private String yearLength;
    private String atmosphericComposition;
    private String surfaceComposition;
    private String pressure;
    @ColumnDefault("false")
    private boolean breathable;
    private String climateTypes;
    private String seasons;
    private String biomes;
    private String averageTemperature;
    private String extremeEvents;
    @ColumnDefault("false")
    private boolean presenceOfLife;

    public PlanetObject(int orbitalNumber, String explorationLevel, boolean stableOrbit, String dayLength, String yearLength, String atmosphericComposition, String surfaceComposition, String pressure, boolean breathable, String climateTypes, String seasons, String biomes, String averageTemperature, String extremeEvents, boolean presenceOfLife){
        super(orbitalNumber, explorationLevel, stableOrbit);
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
