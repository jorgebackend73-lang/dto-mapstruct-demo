package com.example.dto_mapstruct_demo.service;

import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;


import com.example.dto_mapstruct_demo.dao.UserDao;
import com.example.dto_mapstruct_demo.dto.UserResponse;
import com.example.dto_mapstruct_demo.entity.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    @Override
    public UserResponse getUserById(long id) {

        UserResponse userResponse = null; // variable local inicializada a null

        // Mapeo manual entre la entidad User y el DTO UserResponse

        // findById manda optional a user, si no se encuentra se lanza excepcion
        User user = userDao.findById(id).orElseThrow(() -> new RuntimeException("User not found!!!"));

        // al record userResponse le pasamos los datos recogidos de nuestra entidad 
        // la fecha va especialmente bonita y formateada
        // con toda esa información hemos rellenado un DTO
        userResponse = new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getPassword(),
                DateTimeFormatter.ISO_LOCAL_DATE.format(user.getDateOfBirth()));

        return userResponse;
    }

}
