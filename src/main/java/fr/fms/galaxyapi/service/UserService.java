package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.User;
import fr.fms.galaxyapi.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public Optional<User> findById(Long id){
        return userRepository.findById(id);
    }

    @Transactional
    public User create(User user){
        return userRepository.save(user);
    }

    @Transactional
    public Optional<User> update(Long id, User updatedUser){
        return userRepository.findById(id)
                .map(currentUser -> {
                    currentUser.setUsername(updatedUser.getUsername());
                    currentUser.setEmailAddress(updatedUser.getEmailAddress());
                    currentUser.setPassword(updatedUser.getPassword());
                    currentUser.setContrastTheme(updatedUser.getContrastTheme());
                    currentUser.setLanguage(updatedUser.getLanguage());
                    currentUser.setProjects(updatedUser.getProjects());

                    return userRepository.save(currentUser);
                });
    }

    @Transactional
    public boolean deleteById(Long id){
        if(userRepository.existsById(id)){
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
