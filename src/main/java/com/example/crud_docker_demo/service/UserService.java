package com.example.crud_docker_demo.service;



import com.example.crud_docker_demo.dto.UserRequest;
import com.example.crud_docker_demo.entity.User;
import com.example.crud_docker_demo.exception.NotFoundException;
import com.example.crud_docker_demo.repo.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;


@Service
@Transactional
public class UserService {
    private final UserRepository repo;


    public UserService(UserRepository repo) { this.repo = repo; }


    public List<User> all() { return repo.findAll(); }


    public User one(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("User " + id + " not found"));
    }


    public User create(UserRequest req) {
        if (repo.existsByEmail(req.getEmail()))
            throw new IllegalArgumentException("Email already in use");
        return repo.save(new User(req.getName(), req.getEmail()));
    }


    public User update(Long id, UserRequest req) {
        User u = one(id);
        u.setName(req.getName());
        u.setEmail(req.getEmail());
        return repo.save(u);
    }


    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("User " + id + " not found");
        repo.deleteById(id);
    }
}