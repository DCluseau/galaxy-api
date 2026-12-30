package fr.fms.galaxyapi.controller;

import fr.fms.galaxyapi.entities.PlanetObject;
import fr.fms.galaxyapi.service.PlanetObjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/planet-object")
public class PlanetObjectController {
    private final PlanetObjectService planetObjectService;

    public PlanetObjectController(PlanetObjectService planetObjectService){
        this.planetObjectService = planetObjectService;
    }

    @GetMapping
    public List<PlanetObject> findAll(){
        return planetObjectService.findAll();
    }

    @GetMapping("/{id}")
    public PlanetObject findOne(@PathVariable Long id){
        return planetObjectService.findById(id).isPresent()? planetObjectService.findById(id).get() : null;
    }

    @PostMapping
    public PlanetObject create(@RequestBody PlanetObject planetObject){
        return planetObjectService.create(planetObject);
    }
}
