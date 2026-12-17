package io.github.hemrycky.delivery_system.dto;

import io.github.hemrycky.delivery_system.enums.DrinkSize;
import io.github.hemrycky.delivery_system.enums.DrinkType;

public record DrinkDTO(DrinkSize size, DrinkType type) {

}
