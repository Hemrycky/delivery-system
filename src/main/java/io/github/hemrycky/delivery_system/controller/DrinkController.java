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

import io.github.hemrycky.delivery_system.dto.DrinkDTO;
import io.github.hemrycky.delivery_system.entity.Drink;
import io.github.hemrycky.delivery_system.service.DrinkService;

@RestController
@RequestMapping("drinks")
public class DrinkController {

    @Autowired
    private DrinkService drinkService;

    @GetMapping
    public ResponseEntity<Iterable<Drink>> findAll() {
        return ResponseEntity.ok(drinkService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Drink> findById(@PathVariable Long id) {
        return ResponseEntity.ok(drinkService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Drink> create(@RequestBody DrinkDTO drinkDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(drinkService.create(drinkDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Drink> update(@PathVariable Long id, @RequestBody DrinkDTO drinkDTO) {
        return ResponseEntity.ok(drinkService.update(id, drinkDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        drinkService.delete(id);
        return ResponseEntity.ok().build();
    }

}
