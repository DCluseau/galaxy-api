package fr.fms.galaxyapi.controller;

import fr.fms.galaxyapi.entities.IntraSystemObject;
import fr.fms.galaxyapi.service.IntraSystemObjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/intra-system-object")
public class IntraSystemObjectController {
    private final IntraSystemObjectService intraSystemObjectService;

    public IntraSystemObjectController(IntraSystemObjectService intraSystemObjectService){
        this.intraSystemObjectService = intraSystemObjectService;
    }

    @GetMapping
    public List<IntraSystemObject> findAll(){
        return intraSystemObjectService.findAll();
    }

    @GetMapping("/{id}")
    public IntraSystemObject findOne(@PathVariable Long id){
        return intraSystemObjectService.findById(id).isPresent()? intraSystemObjectService.findById(id).get() : null;
    }

    @PostMapping
    public IntraSystemObject create(@RequestBody IntraSystemObject intraSystemObject){
        return intraSystemObjectService.create(intraSystemObject);
    }
}
