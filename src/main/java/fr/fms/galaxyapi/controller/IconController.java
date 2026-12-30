package fr.fms.galaxyapi.controller;

import fr.fms.galaxyapi.entities.Icon;
import fr.fms.galaxyapi.service.IconService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/icon")
public class IconController {
    private final IconService iconService;

    public IconController(IconService iconService){
        this.iconService = iconService;
    }

    @GetMapping
    public List<Icon> findAll(){
        return iconService.findAll();
    }

    @GetMapping("/{id}")
    public Icon findOne(@PathVariable Long id){
        return iconService.findById(id).isPresent()? iconService.findById(id).get() : null;
    }

    @PostMapping
    public Icon create(@RequestBody Icon icon){
        return iconService.create(icon);
    }
}
