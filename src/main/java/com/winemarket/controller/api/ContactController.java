package com.winemarket.controller.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.winemarket.dto.ContactRequest;
import com.winemarket.service.ContactService;

@RestController
@RequestMapping("/api/contacto")
public class ContactController {

    private final ContactService contactService;
    public ContactController(ContactService contactService){ this.contactService = contactService; }

    @PostMapping
    public ResponseEntity<?> submit(@RequestBody ContactRequest req){
        contactService.save(req.getNombre(), req.getEmail(), req.getMensaje());
        return ResponseEntity.ok("Mensaje recibido");
    }
}
