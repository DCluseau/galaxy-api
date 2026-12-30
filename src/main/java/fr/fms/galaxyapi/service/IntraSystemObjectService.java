package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.IntraSystemObject;
import fr.fms.galaxyapi.repository.IntraSystemObjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public class IntraSystemObjectService {
    private final IntraSystemObjectRepository intraSystemObjectRepository;

    public IntraSystemObjectService(IntraSystemObjectRepository intraSystemObjectRepository){
        this.intraSystemObjectRepository = intraSystemObjectRepository;
    }

    public List<IntraSystemObject> findAll(){
        return intraSystemObjectRepository.findAll();
    }
    public Optional<IntraSystemObject> findById(Long id){
        return intraSystemObjectRepository.findById(id);
    }

    @Transactional
    public IntraSystemObject create(IntraSystemObject intraSystemObject){
        return intraSystemObjectRepository.save(intraSystemObject);
    }

    @Transactional
    public Optional<IntraSystemObject> update(Long id, IntraSystemObject updatedIntraSystemObject){
        return intraSystemObjectRepository.findById(id)
                .map(currentIntraSystemObject -> {
                    currentIntraSystemObject.setExplorationLevel(updatedIntraSystemObject.getExplorationLevel());
                    currentIntraSystemObject.setOrbitalNumber(updatedIntraSystemObject.getOrbitalNumber());
                    currentIntraSystemObject.setStableOrbit(updatedIntraSystemObject.isStableOrbit());
                    currentIntraSystemObject.setSystem(updatedIntraSystemObject.getSystem());
                    currentIntraSystemObject.setAlias(updatedIntraSystemObject.getAlias());
                    currentIntraSystemObject.setChildrenObjects(updatedIntraSystemObject.getChildrenObjects());
                    currentIntraSystemObject.setDescription(updatedIntraSystemObject.getDescription());
                    currentIntraSystemObject.setDimensions(updatedIntraSystemObject.getDimensions());
                    currentIntraSystemObject.setDiscoveryDate(updatedIntraSystemObject.getDiscoveryDate());
                    currentIntraSystemObject.setExplored(updatedIntraSystemObject.isExplored());
                    currentIntraSystemObject.setFactions(updatedIntraSystemObject.getFactions());
                    currentIntraSystemObject.setGravitation(updatedIntraSystemObject.getGravitation());
                    currentIntraSystemObject.setName(updatedIntraSystemObject.getName());
                    currentIntraSystemObject.setParent(updatedIntraSystemObject.getParent());
                    currentIntraSystemObject.setParticularities(updatedIntraSystemObject.getParticularities());
                    currentIntraSystemObject.setPicture(updatedIntraSystemObject.getPicture());
                    currentIntraSystemObject.setProject(updatedIntraSystemObject.getProject());
                    currentIntraSystemObject.setType(updatedIntraSystemObject.getType());

                    return intraSystemObjectRepository.save(currentIntraSystemObject);
                });
    }

    @Transactional
    public boolean deleteById(Long id){
        if(intraSystemObjectRepository.existsById(id)){
            intraSystemObjectRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
