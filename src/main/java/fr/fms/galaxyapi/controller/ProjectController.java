package fr.fms.galaxyapi.controller;

import fr.fms.galaxyapi.entities.Project;
import fr.fms.galaxyapi.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project")
public class ProjectController {
    private final ProjectService projectService;

    public ProjectController(ProjectService projectService){
        this.projectService = projectService;
    }

    @GetMapping
    public List<Project> findAll(){
        return projectService.findAll();
    }

    @GetMapping("/{id}")
    public Project findOne(@PathVariable Long id){
        return projectService.findById(id).isPresent()? projectService.findById(id).get() : null;
    }

    @PostMapping
    public Project create(@RequestBody Project project){
        return projectService.create(project);
    }
}
