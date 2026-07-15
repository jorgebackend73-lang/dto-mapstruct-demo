package com.example.dto_mapstruct_demo.service;

import org.mapstruct.Mapper;

import com.example.dto_mapstruct_demo.dto.UserResponse;
import com.example.dto_mapstruct_demo.entity.User;

// importante la anotación @Mapper para mapstruct es usable no solo en spring y hay que especificar
// con que modelo lo vamos a usar. Así anotado lo usamos como un bean en spring.
@Mapper(componentModel = "spring")
public interface UserMapper {

    // Método para mappear al UserResponse que es lo que nos devolverá desde el User
    // que le pasemos.
    UserResponse mapUserToUserResponse(User user);

}
