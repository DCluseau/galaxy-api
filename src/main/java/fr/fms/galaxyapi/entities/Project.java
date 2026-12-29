package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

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

    @OneToMany(mappedBy = "project")
    private List<Icon> icons;

    public Project(String name, String galaxyPicture) {
        this.name = name;
        this.galaxyPicture = galaxyPicture;
    }
}
