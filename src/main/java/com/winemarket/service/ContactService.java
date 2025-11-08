package com.winemarket.service;

import org.springframework.stereotype.Service;
import com.winemarket.model.ContactMessage;
import com.winemarket.repository.ContactRepository;

@Service
public class ContactService {
    private final ContactRepository contactRepository;
    public ContactService(ContactRepository contactRepository){ this.contactRepository = contactRepository; }

    public ContactMessage save(String nombre, String email, String mensaje){
        ContactMessage m = new ContactMessage();
        m.setNombre(nombre); m.setEmail(email); m.setMensaje(mensaje);
        return contactRepository.save(m);
    }
}
