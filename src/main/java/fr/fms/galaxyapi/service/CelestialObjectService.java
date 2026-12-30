package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.CelestialObject;
import fr.fms.galaxyapi.repository.CelestialObjectRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public abstract class CelestialObjectService {
    private final CelestialObjectRepository celestialObjectRepository;

    public CelestialObjectService(CelestialObjectRepository celestialObjectRepository) {
        this.celestialObjectRepository = celestialObjectRepository;
    }

    public List<CelestialObject> findAll(){
        return celestialObjectRepository.findAll();
    }
    public Optional<CelestialObject> findById(Long id){
        return celestialObjectRepository.findById(id);
    }

    @Transactional
    public CelestialObject create(CelestialObject myUser){
        return celestialObjectRepository.save(myUser);
    }

    @Transactional
    public Optional<CelestialObject> update(Long id, CelestialObject updatedCelestialObject){
        return celestialObjectRepository.findById(id)
                .map(currentCelestialObject -> {
                    currentCelestialObject.setName(updatedCelestialObject.getName());
                    currentCelestialObject.setDescription(updatedCelestialObject.getDescription());
                    currentCelestialObject.setAlias(updatedCelestialObject.getAlias());
                    currentCelestialObject.setDimensions(updatedCelestialObject.getDimensions());
                    currentCelestialObject.setDiscoveryDate(updatedCelestialObject.getDiscoveryDate());
                    currentCelestialObject.setExplored(updatedCelestialObject.isExplored());
                    currentCelestialObject.setGravitation(updatedCelestialObject.getGravitation());
                    currentCelestialObject.setParent(updatedCelestialObject.getParent());
                    currentCelestialObject.setParticularities(updatedCelestialObject.getParticularities());
                    currentCelestialObject.setPicture(updatedCelestialObject.getPicture());
                    currentCelestialObject.setProject(updatedCelestialObject.getProject());
                    currentCelestialObject.setFactions(updatedCelestialObject.getFactions());
                    currentCelestialObject.setChildrenObjects(updatedCelestialObject.getChildrenObjects());
                    currentCelestialObject.setType(updatedCelestialObject.getType());

                    return celestialObjectRepository.save(currentCelestialObject);
                });
    }

    @Transactional
    public boolean deleteById(Long id){
        if(celestialObjectRepository.existsById(id)){
            celestialObjectRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
