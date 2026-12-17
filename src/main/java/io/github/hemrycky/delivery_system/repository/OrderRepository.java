package io.github.hemrycky.delivery_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.hemrycky.delivery_system.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
