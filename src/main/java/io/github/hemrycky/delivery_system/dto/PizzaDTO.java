package io.github.hemrycky.delivery_system.dto;

import io.github.hemrycky.delivery_system.enums.PizzaCrust;
import io.github.hemrycky.delivery_system.enums.PizzaFlavor;
import io.github.hemrycky.delivery_system.enums.PizzaSize;

public record PizzaDTO(PizzaFlavor flavor, PizzaCrust crust, PizzaSize size) {

}
