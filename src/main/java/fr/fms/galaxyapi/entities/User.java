package fr.fms.galaxyapi.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String username;
    private String emailAddress;
    private String password;
    private String language;
    private boolean contrastTheme;

    public User(String username, String emailAddress, String password, String language, boolean contrastTheme){
        this.username = username;
        this.emailAddress = emailAddress;
        this.password = password;
        this.language = language;
        this.contrastTheme = contrastTheme;
    }
}
