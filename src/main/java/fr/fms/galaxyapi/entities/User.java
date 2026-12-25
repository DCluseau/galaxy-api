package fr.fms.galaxyapi.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.ColumnDefault;

import java.util.ArrayList;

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
    @ColumnDefault("false")
    private boolean contrastTheme;

    @OneToMany(mappedBy = "user")
    private ArrayList<Project> projects;

    public User(String username, String emailAddress, String password, String language, boolean contrastTheme, ArrayList<Project> projects){
        this.username = username;
        this.emailAddress = emailAddress;
        this.password = password;
        this.language = language;
        this.contrastTheme = contrastTheme;
        this.projects = new ArrayList<Project>(projects);
    }

    public boolean getContrastTheme(){
        return this.contrastTheme;
    }
}
