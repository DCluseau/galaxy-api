package fr.fms.galaxyapi.controller;

import fr.fms.galaxyapi.entities.MyUser;
import fr.fms.galaxyapi.service.MyUserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/my-user")
public class MyUserController {
    private final MyUserService myUserService;

    public MyUserController(MyUserService myUserService){
        this.myUserService = myUserService;
    }

    @GetMapping
    public List<MyUser> findAll(){
        return myUserService.findAll();
    }

    @GetMapping("/{id}")
    public MyUser findOne(@PathVariable Long id){
        return myUserService.findById(id).isPresent()? myUserService.findById(id).get() : null;
    }

    @PostMapping
    public MyUser create(@RequestBody MyUser myUser){
        return myUserService.create(myUser);
    }
}
