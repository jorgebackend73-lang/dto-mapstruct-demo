package com.example.dto_mapstruct_demo.service;

// import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;

import com.example.dto_mapstruct_demo.dao.UserDao;
import com.example.dto_mapstruct_demo.dto.UserResponse;
import com.example.dto_mapstruct_demo.entity.Contact;
import com.example.dto_mapstruct_demo.entity.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    // preparamos para que se inyecte de forma automatica como dependencia por el
    // constructor de DTO
    private final UserMapper userMapper;

    private final ContactService contactService;

    @Override
    public UserResponse getUserById(long id) {

        UserResponse userResponse = null; // variable local inicializada a null

        User user = userDao.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found!!!"));
        Contact contact = contactService.getContactById(id);

        userResponse = userMapper.mapUserAndContactToUserResponse(user, contact);

        // Mapeo manual entre la entidad User y el DTO UserResponse

        // findById manda optional a user, si no se encuentra se lanza excepcion
        // User user = userDao.findById(id).orElseThrow(() -> new RuntimeException("User
        // not found!!!"));

        // al record userResponse le pasamos los datos recogidos de nuestra entidad
        // la fecha va especialmente bonita y formateada
        // con toda esa información hemos rellenado un DTO
        // userResponse = new UserResponse(
        // user.getId(),
        // user.getUsername(),
        // user.getPassword(),
        // DateTimeFormatter.ISO_LOCAL_DATE.format(user.getDateOfBirth()));
        // Forma manual comentada ^^

        // ahora todo lo hace de forma auto el mapstruct que ponemos a continuación:
        // userResponse = userMapper.mapUserToUserResponse(user);

        return userResponse;
    }

}
