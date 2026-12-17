package io.github.hemrycky.delivery_system.enums;

import java.math.BigDecimal;

public enum PizzaSize {
    
    SMALL(new BigDecimal(40)),
    MEDIUM(new BigDecimal(47.5)),
    LARGE(new BigDecimal(55.0));

    private final BigDecimal price;

    PizzaSize(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getPrice() {
        return price;
    }

}
