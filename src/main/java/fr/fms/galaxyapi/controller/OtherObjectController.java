package fr.fms.galaxyapi.controller;

import fr.fms.galaxyapi.entities.OtherObject;
import fr.fms.galaxyapi.service.OtherObjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/other-object")
public class OtherObjectController {
    private final OtherObjectService otherObjectService;

    public OtherObjectController(OtherObjectService otherObjectService){
        this.otherObjectService = otherObjectService;
    }

    @GetMapping
    public List<OtherObject> findAll(){
        return otherObjectService.findAll();
    }

    @GetMapping("/{id}")
    public OtherObject findOne(@PathVariable Long id){
        return otherObjectService.findById(id).isPresent()? otherObjectService.findById(id).get() : null;
    }

    @PostMapping
    public OtherObject create(@RequestBody OtherObject otherObject){
        return otherObjectService.create(otherObject);
    }
}
