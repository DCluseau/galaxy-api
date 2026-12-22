package fr.fms.galaxyapi.repository;

import fr.fms.galaxyapi.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
