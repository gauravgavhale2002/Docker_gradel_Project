package com.example.crud_docker_demo.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public class UserRequest {
    @NotBlank
    private String name;
    @Email
    private String email;


    public String getName() { return name; }
    public String getEmail() { return email; }


    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
}