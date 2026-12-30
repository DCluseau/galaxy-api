package fr.fms.galaxyapi.controller;

import fr.fms.galaxyapi.entities.Faction;
import fr.fms.galaxyapi.service.FactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faction")
public class FactionController {
    private final FactionService factionService;

    public FactionController(FactionService factionService){
        this.factionService = factionService;
    }

    @GetMapping
    public List<Faction> findAll(){
        return factionService.findAll();
    }

    @GetMapping("/{id}")
    public Faction findOne(@PathVariable Long id){
        return factionService.findById(id).isPresent()? factionService.findById(id).get() : null;
    }

    @PostMapping
    public Faction create(@RequestBody Faction faction){
        return factionService.create(faction);
    }
}
