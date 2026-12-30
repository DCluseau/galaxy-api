package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.OtherObject;
import fr.fms.galaxyapi.repository.OtherObjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public class OtherObjectService {
    private final OtherObjectRepository otherObjectRepository;

    public OtherObjectService(OtherObjectRepository otherObjectRepository){
        this.otherObjectRepository = otherObjectRepository;
    }

    public List<OtherObject> findAll(){
        return otherObjectRepository.findAll();
    }
    public Optional<OtherObject> findById(Long id){
        return otherObjectRepository.findById(id);
    }

    @Transactional
    public OtherObject create(OtherObject otherObject){
        return otherObjectRepository.save(otherObject);
    }

    @Transactional
    public Optional<OtherObject> update(Long id, OtherObject updatedOtherObject){
        return otherObjectRepository.findById(id)
                .map(currentOtherObject -> {
                    currentOtherObject.setName(updatedOtherObject.getName());
                    currentOtherObject.setDescription(updatedOtherObject.getDescription());
                    currentOtherObject.setAlias(updatedOtherObject.getAlias());
                    currentOtherObject.setDimensions(updatedOtherObject.getDimensions());
                    currentOtherObject.setDiscoveryDate(updatedOtherObject.getDiscoveryDate());
                    currentOtherObject.setExplored(updatedOtherObject.isExplored());
                    currentOtherObject.setGravitation(updatedOtherObject.getGravitation());
                    currentOtherObject.setParent(updatedOtherObject.getParent());
                    currentOtherObject.setParticularities(updatedOtherObject.getParticularities());
                    currentOtherObject.setPicture(updatedOtherObject.getPicture());
                    currentOtherObject.setProject(updatedOtherObject.getProject());
                    currentOtherObject.setFactions(updatedOtherObject.getFactions());
                    currentOtherObject.setChildrenObjects(updatedOtherObject.getChildrenObjects());
                    currentOtherObject.setType(updatedOtherObject.getType());

                    return otherObjectRepository.save(currentOtherObject);
                });
    }

    @Transactional
    public boolean deleteById(Long id){
        if(otherObjectRepository.existsById(id)){
            otherObjectRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
