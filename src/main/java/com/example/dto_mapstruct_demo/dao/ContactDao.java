package com.example.dto_mapstruct_demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dto_mapstruct_demo.entity.Contact;





public interface ContactDao extends JpaRepository<Contact, Long> {

}