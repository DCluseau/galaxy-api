package fr.fms.galaxyapi.config;

import fr.fms.galaxyapi.entities.MyUser;
import fr.fms.galaxyapi.entities.Project;
import fr.fms.galaxyapi.repository.ProjectRepository;
import fr.fms.galaxyapi.service.MyUserService;
import fr.fms.galaxyapi.service.ProjectService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class DataInitializer implements CommandLineRunner{

    private final MyUserService myUserService;
    private final ProjectService projectService;

    public DataInitializer(MyUserService myUserService, ProjectService projectService){
        this.myUserService = myUserService;
        this.projectService = projectService;
    }

    @Override
    public void run(String ... args) throws Exception{
        if(myUserService.findAll().isEmpty()){
            myUserService.create(
                    new MyUser("Admin", "toto@toto.com", "root", "Français", false)
            );
        }
        if(projectService.findAll().isEmpty()){
            projectService.create(
                    new Project("Galaxy", "url/url")
            );
        }
    }
}
