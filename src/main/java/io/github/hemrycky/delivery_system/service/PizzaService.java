package io.github.hemrycky.delivery_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.github.hemrycky.delivery_system.dto.PizzaDTO;
import io.github.hemrycky.delivery_system.entity.Pizza;
import io.github.hemrycky.delivery_system.exception.ResourceNotFoundException;
import io.github.hemrycky.delivery_system.repository.PizzaRepository;

@Service
public class PizzaService {

    @Autowired
    private PizzaRepository pizzaRepository;

    public List<Pizza> findAll() {
        return pizzaRepository.findAll();
    }

    public List<Pizza> findAllById(List<Long> ids) {
        return pizzaRepository.findAllById(ids);
    }

    public Pizza findById(Long id) {
        return pizzaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Pizza não encontrada."));
    }

    public Pizza create(PizzaDTO pizzaDTO) {
        Pizza pizza = new Pizza(pizzaDTO.flavor(), pizzaDTO.crust(), pizzaDTO.size());
        return pizzaRepository.save(pizza);
    }

    public Pizza update(Long id, PizzaDTO pizzaDTO) {
        Pizza pizza = findById(id);
        if (pizza != null) {
            pizza.setId(id);
            pizza.setFlavor(pizzaDTO.flavor());
            pizza.setCrust(pizzaDTO.crust());
            pizza.setSize(pizzaDTO.size());
            return pizzaRepository.save(pizza);
        }
        return null;
    }

    public void delete(Long id) {
        pizzaRepository.deleteById(id);
    }

}
