package fr.fms.galaxyapi.controller;

import fr.fms.galaxyapi.entities.StarObject;
import fr.fms.galaxyapi.service.StarObjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/star-object")
public class StarObjectController {
    private final StarObjectService starObjectService;

    public StarObjectController(StarObjectService starObjectService){
        this.starObjectService = starObjectService;
    }

    @GetMapping
    public List<StarObject> findAll(){
        return starObjectService.findAll();
    }

    @GetMapping("/{id}")
    public StarObject findOne(@PathVariable Long id){
        return starObjectService.findById(id).isPresent()? starObjectService.findById(id).get() : null;
    }

    @PostMapping
    public StarObject create(@RequestBody StarObject starObject){
        return starObjectService.create(starObject);
    }
}
