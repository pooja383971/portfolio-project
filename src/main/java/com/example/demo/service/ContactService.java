package com.example.demo.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.example.demo.repository.ContactRepository;
import com.example.demo.model.Contact;

@Service
public class ContactService {

    private final ContactRepository contactRepository;

    // Constructor Injection
    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public Contact saveContact(Contact contact) {
        return contactRepository.save(contact);
    }

    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }
}