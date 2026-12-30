package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.Icon;
import fr.fms.galaxyapi.repository.IconRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public class IconService {
    private final IconRepository iconRepository;

    public IconService(IconRepository iconRepository){
        this.iconRepository = iconRepository;
    }

    public List<Icon> findAll(){
        return iconRepository.findAll();
    }
    public Optional<Icon> findById(Long id){
        return iconRepository.findById(id);
    }

    @Transactional
    public Icon create(Icon icon){
        return iconRepository.save(icon);
    }

    @Transactional
    public Optional<Icon> update(Long id, Icon updatedIcon){
        return iconRepository.findById(id)
                .map(currentIcon -> {
                    currentIcon.setName(updatedIcon.getName());
                    currentIcon.setPicture(updatedIcon.getPicture());
                    currentIcon.setProject(updatedIcon.getProject());
                    currentIcon.setType(updatedIcon.getType());

                    return iconRepository.save(currentIcon);
                });
    }

    @Transactional
    public boolean deleteById(Long id){
        if(iconRepository.existsById(id)){
            iconRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
