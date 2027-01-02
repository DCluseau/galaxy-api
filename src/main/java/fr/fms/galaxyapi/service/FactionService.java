package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.CelestialObject;
import fr.fms.galaxyapi.entities.Faction;
import fr.fms.galaxyapi.repository.CelestialObjectRepository;
import fr.fms.galaxyapi.repository.FactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public class FactionService {
    private final FactionRepository factionRepository;
    private final CelestialObjectRepository celestialObjectRepository;

    public FactionService(FactionRepository factionRepository,
                          CelestialObjectRepository celestialObjectRepository){
        this.factionRepository = factionRepository;
        this.celestialObjectRepository = celestialObjectRepository;
    }

    public List<Faction> findAll(){
        return factionRepository.findAll();
    }
    public Optional<Faction> findById(Long id){
        return factionRepository.findById(id);
    }

    @Transactional
    public Faction create(Faction faction){
        return factionRepository.save(faction);
    }

    @Transactional
    public Optional<Faction> update(Long id, Faction updatedFaction){
        return factionRepository.findById(id)
                .map(currentFaction -> {
                    currentFaction.setName(updatedFaction.getName());
                    currentFaction.setDescription(updatedFaction.getDescription());
                    currentFaction.setCelestialObjects(updatedFaction.getCelestialObjects());

                    return factionRepository.save(currentFaction);
                });
    }

    @Transactional
    public void addCelestialObject(Long idFaction, Long idCelestialObject){
        Faction faction =  factionRepository.findById(idFaction)
                .orElseThrow(() -> new RuntimeException("Faction not found"));
        CelestialObject celestialObject = celestialObjectRepository.findById(idCelestialObject)
                .orElseThrow(() -> new RuntimeException("Celestial object not found"));
        faction.getCelestialObjects().add(celestialObject);
        celestialObject.getFactions().add(faction);
        factionRepository.save(faction);
    }

    @Transactional
    public boolean deleteById(Long id){
        if(factionRepository.existsById(id)){
            factionRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
