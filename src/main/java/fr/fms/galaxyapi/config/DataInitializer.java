package fr.fms.galaxyapi.config;

import fr.fms.galaxyapi.entities.*;
import fr.fms.galaxyapi.entities.System;
import fr.fms.galaxyapi.repository.ProjectRepository;
import fr.fms.galaxyapi.service.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner{

    private final MyUserService myUserService;
    private final ProjectService projectService;
    private final SystemService systemService;
    private final FactionService factionService;
    private final TypeService typeService;
    private final IconService iconService;
    private final IntraSystemObjectService intraSystemObjectService;
    private final OtherObjectService otherObjectService;
    private final PlanetObjectService planetObjectService;
    private final StarObjectService starObjectService;

    public DataInitializer(MyUserService myUserService,
                           ProjectService projectService,
                           SystemService systemService,
                           FactionService factionService,
                           TypeService typeService,
                           IconService iconService,
                           IntraSystemObjectService intraSystemObjectService,
                           OtherObjectService otherObjectService,
                           PlanetObjectService planetObjectService,
                           StarObjectService starObjectService
    ){
        this.myUserService = myUserService;
        this.projectService = projectService;
        this.systemService = systemService;
        this.factionService = factionService;
        this.typeService = typeService;
        this.iconService = iconService;
        this.intraSystemObjectService = intraSystemObjectService;
        this.otherObjectService = otherObjectService;
        this.planetObjectService = planetObjectService;
        this.starObjectService = starObjectService;
    }

    @Override
    public void run(String ... args) throws Exception{
        // WARNING //
//        Only use for tests purposes
        // Empty lists and sets
        Set<Faction> factions = new HashSet<>();
        List<CelestialObject> childrenObjects = new ArrayList<>();
        MyUser user1 = new MyUser("Admin", "toto@toto.com", "root", "Français", false);
        user1 = myUserService.create(user1);

        Project project1 = new Project("Galaxy", "url/url", user1);
        projectService.create(project1);

        Type type1 = new Type("type1");
        typeService.create(type1);

        Faction faction1 = new Faction("faction1", "", null);
        factionService.create(faction1);

        System system1 = new System("name",
                "alias",
                "desc",
                false,
                "disc",
                "dim",
                "grav",
                "part",
                "picture",
                project1,
                type1,
                null,
                factions,
                childrenObjects,
                20.0,
                50.0,
                "sector"
        );
        systemService.create(system1);
        StarObject starObject = new StarObject(
                0, "0%", true, "Jaune",
                "10000",
                3,
                "troisième zone",
                "Soleil",
                "sol",
                true,
                "2000",
                "",
                "",
                "",
                "url",
                project1,
                type1,
                null,
                factions,
                childrenObjects
        );
    }
}
