package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.System;
import fr.fms.galaxyapi.repository.SystemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public class SystemService {
    private final SystemRepository systemRepository;

    public SystemService(SystemRepository systemRepository){
        this.systemRepository = systemRepository;
    }

    public List<System> findAll(){
        return systemRepository.findAll();
    }
    public Optional<System> findById(Long id){
        return systemRepository.findById(id);
    }

    @Transactional
    public System create(System system){
        return systemRepository.save(system);
    }

    @Transactional
    public Optional<System> update(Long id, System updatedSystem){
        return systemRepository.findById(id)
                .map(currentSystem -> {
                    currentSystem.setCoordinateX(updatedSystem.getCoordinateX());
                    currentSystem.setCoordinateY(updatedSystem.getCoordinateY());
                    currentSystem.setSector(updatedSystem.getSector());
                    currentSystem.setAlias(updatedSystem.getAlias());
                    currentSystem.setDescription(updatedSystem.getDescription());
                    currentSystem.setDimensions(updatedSystem.getDimensions());
                    currentSystem.setDiscoveryDate(updatedSystem.getDiscoveryDate());
                    currentSystem.setExplored(updatedSystem.isExplored());
                    currentSystem.setGravitation(updatedSystem.getGravitation());
                    currentSystem.setName(updatedSystem.getName());
                    currentSystem.setParticularities(updatedSystem.getParticularities());
                    currentSystem.setPicture(updatedSystem.getPicture());
                    currentSystem.setParent(updatedSystem.getParent());
                    currentSystem.setProject(updatedSystem.getProject());
                    currentSystem.setFactions(updatedSystem.getFactions());
                    currentSystem.setChildrenObjects(updatedSystem.getChildrenObjects());
                    currentSystem.setType(updatedSystem.getType());

                    return systemRepository.save(currentSystem);
                });
    }

    @Transactional
    public boolean deleteById(Long id){
        if(systemRepository.existsById(id)){
            systemRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
