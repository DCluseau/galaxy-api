package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString @Builder
public class MyUser implements Serializable {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String emailAddress;
    private String password;
    private String language;
    @ColumnDefault("false")
    private boolean contrastTheme;

    @OneToMany(mappedBy = "myUser")
    private List<Project> projects;

    public MyUser(String username, String emailAddress, String password, String language, boolean contrastTheme){
        this.username = username;
        this.emailAddress = emailAddress;
        this.password = password;
        this.language = language;
        this.contrastTheme = contrastTheme;
    }

    public boolean getContrastTheme(){
        return this.contrastTheme;
    }
}
