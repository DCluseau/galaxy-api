package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.Type;
import fr.fms.galaxyapi.repository.TypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public class TypeService {
    private final TypeRepository typeRepository;

    public TypeService(TypeRepository typeRepository){
        this.typeRepository = typeRepository;
    }

    public List<Type> findAll(){
        return typeRepository.findAll();
    }
    public Optional<Type> findById(Long id){
        return typeRepository.findById(id);
    }

    @Transactional
    public Type create(Type type){
        return typeRepository.save(type);
    }

    @Transactional
    public Optional<Type> update(Long id, Type updatedType){
        return typeRepository.findById(id)
                .map(currentType -> {
                    currentType.setName(updatedType.getName());
                    currentType.setCelestialObjects(updatedType.getCelestialObjects());
                    currentType.setIcons(updatedType.getIcons());

                    return typeRepository.save(currentType);
                });
    }

    @Transactional
    public boolean deleteById(Long id){
        if(typeRepository.existsById(id)){
            typeRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
