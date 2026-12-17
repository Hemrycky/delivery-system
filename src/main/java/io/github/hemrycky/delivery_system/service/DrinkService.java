package io.github.hemrycky.delivery_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.github.hemrycky.delivery_system.dto.DrinkDTO;
import io.github.hemrycky.delivery_system.entity.Drink;
import io.github.hemrycky.delivery_system.exception.ResourceNotFoundException;
import io.github.hemrycky.delivery_system.repository.DrinkRepository;

@Service
public class DrinkService {

    @Autowired
    private DrinkRepository drinkRepository;

    public List<Drink> findAll() {
        return drinkRepository.findAll();
    }

    public List<Drink> findAllById(List<Long> ids) {
        return drinkRepository.findAllById(ids);
    }

    public Drink findById(Long id) {
        return drinkRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Bebida não encontrada."));
    }

    public Drink create(DrinkDTO drinkDTO) {
        Drink drink = new Drink(drinkDTO.size(), drinkDTO.type());
        return drinkRepository.save(drink);
    }

    public Drink update(Long id, DrinkDTO drinkDTO) {
        Drink drink = findById(id);
        if (drink != null) {
            drink.setId(id);
            drink.setSize(drinkDTO.size());
            drink.setType(drinkDTO.type());
            return drinkRepository.save(drink);
        }
        return null;
    }

    public void delete(Long id) {
        drinkRepository.deleteById(id);
    }

}
