package io.github.hemrycky.delivery_system.dto;

import java.util.List;

public record OrderDTO(String name, String cep, List<Long> pizzasIds, List<Long> drinksIds) {

}
