package fr.fms.galaxyapi.repository;

import fr.fms.galaxyapi.entities.MyUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MyUserRepository extends JpaRepository<MyUser, Long> {
}
