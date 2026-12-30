package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.Faction;
import fr.fms.galaxyapi.repository.FactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public class FactionService {
    private final FactionRepository factionRepository;

    public FactionService(FactionRepository factionRepository){
        this.factionRepository = factionRepository;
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
    public boolean deleteById(Long id){
        if(factionRepository.existsById(id)){
            factionRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
