package com.example.dto_mapstruct_demo.service;

import org.springframework.stereotype.Service;

import com.example.dto_mapstruct_demo.dao.ContactDao;
import com.example.dto_mapstruct_demo.entity.Contact;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {

private final ContactDao contactDao;

@Override
public Contact getContactById(long id) {
return contactDao.findById(id).get();
}

}
