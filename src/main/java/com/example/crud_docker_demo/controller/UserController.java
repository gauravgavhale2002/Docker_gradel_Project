package com.example.crud_docker_demo.controller;



import com.example.crud_docker_demo.dto.UserRequest;
import com.example.crud_docker_demo.entity.User;
import com.example.crud_docker_demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;


    public UserController(UserService service) { this.service = service; }


    @GetMapping
    public List<User> all() { return service.all(); }


    @GetMapping("/{id}")
    public User one(@PathVariable Long id) { return service.one(id); }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@Valid @RequestBody UserRequest req) { return service.create(req); }


    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @Valid @RequestBody UserRequest req) {
        return service.update(id, req);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}