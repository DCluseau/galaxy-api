package fr.fms.galaxyapi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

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

    public Icon(String name, String picture) {
        this.name = name;
        this.picture = picture;
    }
}
