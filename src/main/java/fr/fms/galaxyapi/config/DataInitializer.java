package fr.fms.galaxyapi.config;

import fr.fms.galaxyapi.entities.MyUser;
import fr.fms.galaxyapi.entities.Project;
import fr.fms.galaxyapi.service.MyUserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class DataInitializer implements CommandLineRunner{

    private final MyUserService myUserService;

    public DataInitializer(MyUserService myUserService){
        this.myUserService = myUserService;
    }

    @Override
    public void run(String ... args) throws Exception{
        if(myUserService.findAll().isEmpty()){
            myUserService.create(
                    new MyUser("Admin", "toto@toto.com", "root", "Français", false)
            );
        }
    }
}
