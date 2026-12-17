package io.github.hemrycky.delivery_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.hemrycky.delivery_system.dto.PizzaDTO;
import io.github.hemrycky.delivery_system.entity.Pizza;
import io.github.hemrycky.delivery_system.service.PizzaService;

@RestController
@RequestMapping("pizzas")
public class PizzaController {

    @Autowired
    private PizzaService pizzaService;

    @GetMapping
    public ResponseEntity<Iterable<Pizza>> findAll() {
        return ResponseEntity.ok(pizzaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pizza> findById(@PathVariable Long id) {
        return ResponseEntity.ok(pizzaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Pizza> create(@RequestBody PizzaDTO pizzaDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pizzaService.create(pizzaDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pizza> update(@PathVariable Long id, @RequestBody PizzaDTO pizzaDTO) {
        return ResponseEntity.ok(pizzaService.update(id, pizzaDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        pizzaService.delete(id);
        return ResponseEntity.ok().build();
    }

}
