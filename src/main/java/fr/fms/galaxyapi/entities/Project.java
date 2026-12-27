package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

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
    private MyUser myUser;

    @OneToMany
    private ArrayList<Icon> icons;

    public Project(String name, String galaxyPicture, MyUser myUser, ArrayList<Icon> icons) {
        this.name = name;
        this.galaxyPicture = galaxyPicture;
        this.myUser = myUser;
        this.icons = icons;
    }
}
