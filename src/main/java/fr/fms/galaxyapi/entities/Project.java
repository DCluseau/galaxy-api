package fr.fms.galaxyapi.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor @AllArgsConstructor @Data @ToString
public class Project  implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String galaxyPicture;

    @JsonBackReference
    @ManyToOne
    private MyUser myUser;

    @JsonManagedReference
    @OneToMany(mappedBy = "project")
    private List<Icon> icons;

    public Project(String name, String galaxyPicture, MyUser myUser) {
        this.name = name;
        this.galaxyPicture = galaxyPicture;
        this.myUser = myUser;
    }
}
