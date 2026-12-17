package io.github.hemrycky.delivery_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.github.hemrycky.delivery_system.dto.OrderDTO;
import io.github.hemrycky.delivery_system.entity.Address;
import io.github.hemrycky.delivery_system.entity.Drink;
import io.github.hemrycky.delivery_system.entity.Order;
import io.github.hemrycky.delivery_system.entity.Pizza;
import io.github.hemrycky.delivery_system.exception.ResourceNotFoundException;
import io.github.hemrycky.delivery_system.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private ViaCepService viaCepService;

    @Autowired
    private PizzaService pizzaService;
    
    @Autowired
    private DrinkService drinkService;

    @Autowired
    private OrderRepository orderRepository;

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(Long id) {
        return orderRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado."));
    }

    public Order create(OrderDTO orderDTO) {
        Order order = setOrderInfos(null, orderDTO);
        return orderRepository.save(order);
    }

    public Order update(Long id, OrderDTO orderDTO) {
        Order order = setOrderInfos(id, orderDTO);
        return orderRepository.save(order);
    }

    public void delete(Long id) {
        orderRepository.deleteById(id);
    }

    private Order setOrderInfos(Long id, OrderDTO orderDTO) {
        Order order = null;
        Address address = viaCepService.getAddressByCep(orderDTO.cep());
        List<Pizza> pizzas = pizzaService.findAllById(orderDTO.pizzasIds());
        List<Drink> drinks = drinkService.findAllById(orderDTO.drinksIds());
        if (id != null) {
            order = findById(id);
            if (order != null) {
                order.setId(id);
                order.setAddress(address);
                order.setPizzas(pizzas);
            }
        } else {
            order = new Order(orderDTO.name(), address, pizzas, drinks);
        }
        return order;
    }

}
