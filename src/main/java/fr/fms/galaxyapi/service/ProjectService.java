package fr.fms.galaxyapi.service;

import fr.fms.galaxyapi.entities.Project;
import fr.fms.galaxyapi.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
public class ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository){
        this.projectRepository = projectRepository;
    }

    public List<Project> findAll(){
        return projectRepository.findAll();
    }

    public Optional<Project> findById(Long id){
        return projectRepository.findById(id);
    }

    @Transactional
    public Project create(Project project){
        return projectRepository.save(project);
    }

    @Transactional
    public Optional<Project> update(Long id, Project project){
        return projectRepository.findById(id).map(currentProject -> {
            currentProject.setName(project.getName());
            currentProject.setGalaxyPicture(project.getGalaxyPicture());
            return projectRepository.save(currentProject);
        });
    }

    @Transactional
    public boolean deleteById(Long id){
        if(projectRepository.existsById(id)){
            projectRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
