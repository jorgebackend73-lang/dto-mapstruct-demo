package com.example.dto_mapstruct_demo.service;

import com.example.dto_mapstruct_demo.dto.UserResponse;

public interface UserService {
    // Este método coge lo que devuelve getUserById para confeccionar el UserResponse 
    // o convertir la entidad a un dto mediante el mapper mapstruct que mapea en 
    // tiempo de compilación.
    UserResponse getUserById(long id);
}