package com.winemarket.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.winemarket.model.Order;

/**
 * Spring Data repository for Order documents.
 * Extending MongoRepository provides save(Order) and other CRUD methods.
 */
@Repository
public interface OrderRepository extends MongoRepository<Order, String> {
	List<Order> findByUserId(String userId);
	List<Order> findByEstado(String estado);
	// List<Order> findByCreatedAtBetween(Instant from, Instant to);
}
