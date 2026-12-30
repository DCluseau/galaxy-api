package fr.fms.galaxyapi.controller;

import fr.fms.galaxyapi.entities.CelestialObject;
import fr.fms.galaxyapi.service.CelestialObjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/celestial-object")
public class CelestialObjectController {
    private final CelestialObjectService celestialObjectService;

    public CelestialObjectController(CelestialObjectService celestialObjectService){
        this.celestialObjectService = celestialObjectService;
    }

    @GetMapping
    public List<CelestialObject> findAll(){
        return celestialObjectService.findAll();
    }

    @GetMapping("/{id}")
    public CelestialObject findOne(@PathVariable Long id){
        return celestialObjectService.findById(id).isPresent()? celestialObjectService.findById(id).get() : null;
    }

    @PostMapping
    public CelestialObject create(@RequestBody CelestialObject celestialObject){
        return celestialObjectService.create(celestialObject);
    }
}
