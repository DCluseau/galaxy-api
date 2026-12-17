package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import fr.fms.galaxyapi.entities.User;

import java.util.ArrayList;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String galaxyPicture;

    @ManyToOne
    private User user;

    @OneToMany
    private ArrayList<Icon> icons;

    public Project(String name, String galaxyPicture, User user, ArrayList<Icon> icons) {
        this.name = name;
        this.galaxyPicture = galaxyPicture;
        this.user = user;
        this.icons = icons;
    }
}
