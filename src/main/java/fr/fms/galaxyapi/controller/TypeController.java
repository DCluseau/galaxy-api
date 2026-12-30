package fr.fms.galaxyapi.controller;

import fr.fms.galaxyapi.entities.Type;
import fr.fms.galaxyapi.service.TypeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/type")
public class TypeController {
    private final TypeService typeService;

    public TypeController(TypeService myUserService){
        this.typeService = myUserService;
    }

    @GetMapping
    public List<Type> findAll(){
        return typeService.findAll();
    }

    @GetMapping("/{id}")
    public Type findOne(@PathVariable Long id){
        return typeService.findById(id).isPresent()? typeService.findById(id).get() : null;
    }

    @PostMapping
    public Type create(@RequestBody Type type){
        return typeService.create(type);
    }
}
