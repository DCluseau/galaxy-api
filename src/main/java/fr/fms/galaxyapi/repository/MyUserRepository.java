package fr.fms.galaxyapi.repository;

import fr.fms.galaxyapi.entities.MyUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MyUserRepository extends JpaRepository<MyUser, Long> {
    Optional<MyUser> findByEmailAddress(String emailAddress);
}
