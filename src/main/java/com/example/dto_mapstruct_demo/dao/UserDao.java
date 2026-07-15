package com.example.dto_mapstruct_demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dto_mapstruct_demo.entity.User;


public interface UserDao extends JpaRepository<User, Long>{

}