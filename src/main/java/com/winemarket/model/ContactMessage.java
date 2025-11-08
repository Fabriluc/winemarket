package com.winemarket.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "contact_messages")
public class ContactMessage {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String email;
    @Column(length = 2000)
    private String mensaje;
    private Instant createdAt = Instant.now();

    public ContactMessage() {}
    // getters/setters
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public String getEmail(){ return email; }
    public void setEmail(String email){ this.email = email; }
    public String getMensaje(){ return mensaje; }
    public void setMensaje(String mensaje){ this.mensaje = mensaje; }
    public Instant getCreatedAt(){ return createdAt; }
    public void setCreatedAt(Instant createdAt){ this.createdAt = createdAt; }
}
