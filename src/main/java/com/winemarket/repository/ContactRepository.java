package com.winemarket.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.winemarket.model.Contact;

/**
 * Repositorio Spring Data para Contact.
 * Extender MongoRepository proporciona save, findById, findAll, delete, etc.
 */
@Repository
public interface ContactRepository extends MongoRepository<Contact, String> {
	// Consultas de conveniencia
	List<Contact> findByEmail(String email);
	List<Contact> findByStatus(String status);
	// Añadir más métodos query si los necesitas, por ejemplo:
	// List<Contact> findByCreatedAtBetween(Instant from, Instant to);
}
