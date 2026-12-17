package io.github.hemrycky.delivery_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import io.github.hemrycky.delivery_system.entity.Pizza;

@Repository
public interface PizzaRepository extends JpaRepository<Pizza, Long> {

}
