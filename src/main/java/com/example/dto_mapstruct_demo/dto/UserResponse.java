package com.example.dto_mapstruct_demo.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

// La siguiente anotacion es para que el proceso de deserializacion solo muestre
// propiedades que no sean NULL
@JsonInclude(JsonInclude.Include.NON_NULL)
public record UserResponse(
long id,
String name,
String password,
String dob //Date Of Birth
) {}