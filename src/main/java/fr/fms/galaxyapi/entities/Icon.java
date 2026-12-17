package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import fr.fms.galaxyapi.entities.Project;

import java.util.ArrayList;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class Icon {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String picture;

    @ManyToOne
    private Project project;

    @ManyToOne
    private Type type;

    public Icon(String name, String picture, Project project, Type type) {
        this.name = name;
        this.picture = picture;
        this.project = project;
        this.type = type;
    }
}
