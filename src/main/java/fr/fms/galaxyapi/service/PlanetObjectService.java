package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.PlanetObject;
import fr.fms.galaxyapi.repository.PlanetObjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public class PlanetObjectService {
    private final PlanetObjectRepository planetObjectRepository;

    public PlanetObjectService(PlanetObjectRepository planetObjectRepository){
        this.planetObjectRepository = planetObjectRepository;
    }

    public List<PlanetObject> findAll(){
        return planetObjectRepository.findAll();
    }
    public Optional<PlanetObject> findById(Long id){
        return planetObjectRepository.findById(id);
    }

    @Transactional
    public PlanetObject create(PlanetObject planetObject){
        return planetObjectRepository.save(planetObject);
    }

    @Transactional
    public Optional<PlanetObject> update(Long id, PlanetObject updatedPlanetObject){
        return planetObjectRepository.findById(id)
                .map(currentPlanetObject -> {
                    currentPlanetObject.setName(updatedPlanetObject.getName());
                    currentPlanetObject.setDescription(updatedPlanetObject.getDescription());
                    currentPlanetObject.setAlias(updatedPlanetObject.getAlias());
                    currentPlanetObject.setDimensions(updatedPlanetObject.getDimensions());
                    currentPlanetObject.setDiscoveryDate(updatedPlanetObject.getDiscoveryDate());
                    currentPlanetObject.setExplored(updatedPlanetObject.isExplored());
                    currentPlanetObject.setGravitation(updatedPlanetObject.getGravitation());
                    currentPlanetObject.setParent(updatedPlanetObject.getParent());
                    currentPlanetObject.setParticularities(updatedPlanetObject.getParticularities());
                    currentPlanetObject.setPicture(updatedPlanetObject.getPicture());
                    currentPlanetObject.setProject(updatedPlanetObject.getProject());
                    currentPlanetObject.setFactions(updatedPlanetObject.getFactions());
                    currentPlanetObject.setChildrenObjects(updatedPlanetObject.getChildrenObjects());
                    currentPlanetObject.setType(updatedPlanetObject.getType());
                    currentPlanetObject.setAtmosphericComposition(updatedPlanetObject.getAtmosphericComposition());
                    currentPlanetObject.setAverageTemperature(updatedPlanetObject.getAverageTemperature());
                    currentPlanetObject.setBiomes(updatedPlanetObject.getBiomes());
                    currentPlanetObject.setBreathable(updatedPlanetObject.isBreathable());
                    currentPlanetObject.setClimateTypes(updatedPlanetObject.getClimateTypes());
                    currentPlanetObject.setDayLength(updatedPlanetObject.getDayLength());
                    currentPlanetObject.setExtremeEvents(updatedPlanetObject.getExtremeEvents());
                    currentPlanetObject.setPresenceOfLife(updatedPlanetObject.isPresenceOfLife());
                    currentPlanetObject.setPressure(updatedPlanetObject.getPressure());
                    currentPlanetObject.setSeasons(updatedPlanetObject.getSeasons());
                    currentPlanetObject.setSurfaceComposition(updatedPlanetObject.getSurfaceComposition());
                    currentPlanetObject.setYearLength(updatedPlanetObject.getYearLength());

                    return planetObjectRepository.save(currentPlanetObject);
                });
    }

    @Transactional
    public boolean deleteById(Long id){
        if(planetObjectRepository.existsById(id)){
            planetObjectRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
