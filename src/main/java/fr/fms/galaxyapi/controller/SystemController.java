package fr.fms.galaxyapi.controller;

import fr.fms.galaxyapi.entities.System;
import fr.fms.galaxyapi.service.SystemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system")
public class SystemController {
    private final SystemService systemService;

    public SystemController(SystemService systemService){
        this.systemService = systemService;
    }

    @GetMapping
    public List<System> findAll(){
        return systemService.findAll();
    }

    @GetMapping("/{id}")
    public System findOne(@PathVariable Long id){
        return systemService.findById(id).isPresent()? systemService.findById(id).get() : null;
    }

    @PostMapping
    public System create(@RequestBody System system){
        return systemService.create(system);
    }
}
