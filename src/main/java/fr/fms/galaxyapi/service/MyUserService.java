package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.MyUser;
import fr.fms.galaxyapi.repository.MyUserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public class MyUserService {
    private final MyUserRepository myUserRepository;

    public MyUserService(MyUserRepository myUserRepository){
        this.myUserRepository = myUserRepository;
    }

    public List<MyUser> findAll(){
        return myUserRepository.findAll();
    }
    public Optional<MyUser> findById(Long id){
        return myUserRepository.findById(id);
    }

    public Optional<MyUser> findByEmailAddress(String email){
        return myUserRepository.findByEmailAddress(email);
    }

    @Transactional
    public MyUser create(MyUser myUser){
        return myUserRepository.save(myUser);
    }

    @Transactional
    public Optional<MyUser> update(Long id, MyUser updatedUser){
        return myUserRepository.findById(id)
                .map(currentUser -> {
                    currentUser.setUsername(updatedUser.getUsername());
                    currentUser.setEmailAddress(updatedUser.getEmailAddress());
                    currentUser.setPassword(updatedUser.getPassword());
                    currentUser.setContrastTheme(updatedUser.getContrastTheme());
                    currentUser.setLanguage(updatedUser.getLanguage());
                    currentUser.setProjects(updatedUser.getProjects());

                    return myUserRepository.save(currentUser);
                });
    }

    @Transactional
    public boolean deleteById(Long id){
        if(myUserRepository.existsById(id)){
            myUserRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
