package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.StarObject;
import fr.fms.galaxyapi.repository.StarObjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public class StarObjectService {
    private final StarObjectRepository starObjectRepository;

    public StarObjectService(StarObjectRepository starObjectRepository){
        this.starObjectRepository = starObjectRepository;
    }

    public List<StarObject> findAll(){
        return starObjectRepository.findAll();
    }
    public Optional<StarObject> findById(Long id){
        return starObjectRepository.findById(id);
    }

    @Transactional
    public StarObject create(StarObject starObject){
        return starObjectRepository.save(starObject);
    }

    @Transactional
    public Optional<StarObject> update(Long id, StarObject updatedStarObject){
        return starObjectRepository.findById(id)
                .map(currentStarObject -> {
                    currentStarObject.setName(updatedStarObject.getName());
                    currentStarObject.setDescription(updatedStarObject.getDescription());
                    currentStarObject.setAlias(updatedStarObject.getAlias());
                    currentStarObject.setDimensions(updatedStarObject.getDimensions());
                    currentStarObject.setDiscoveryDate(updatedStarObject.getDiscoveryDate());
                    currentStarObject.setExplored(updatedStarObject.isExplored());
                    currentStarObject.setGravitation(updatedStarObject.getGravitation());
                    currentStarObject.setParent(updatedStarObject.getParent());
                    currentStarObject.setParticularities(updatedStarObject.getParticularities());
                    currentStarObject.setPicture(updatedStarObject.getPicture());
                    currentStarObject.setProject(updatedStarObject.getProject());
                    currentStarObject.setFactions(updatedStarObject.getFactions());
                    currentStarObject.setChildrenObjects(updatedStarObject.getChildrenObjects());
                    currentStarObject.setType(updatedStarObject.getType());
                    currentStarObject.setAge(updatedStarObject.getAge());
                    currentStarObject.setColors(updatedStarObject.getColors());
                    currentStarObject.setHabitableArea(updatedStarObject.getHabitableArea());
                    currentStarObject.setMainObjectsNumber(updatedStarObject.getMainObjectsNumber());

                    return starObjectRepository.save(currentStarObject);
                });
    }

    @Transactional
    public boolean deleteById(Long id){
        if(starObjectRepository.existsById(id)){
            starObjectRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
