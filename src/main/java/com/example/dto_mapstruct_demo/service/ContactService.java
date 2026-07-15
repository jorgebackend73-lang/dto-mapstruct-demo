package com.example.dto_mapstruct_demo.service;

import com.example.dto_mapstruct_demo.entity.Contact;

public interface ContactService {
Contact getContactById(long id);
}