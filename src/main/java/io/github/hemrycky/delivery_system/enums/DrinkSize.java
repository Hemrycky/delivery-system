package io.github.hemrycky.delivery_system.enums;

import java.math.BigDecimal;

public enum DrinkSize {
    
    CAN(new BigDecimal(5)),
    BOTTLE_600ML(new BigDecimal(8)),
    BOTTLE_2L(new BigDecimal(12));

    private final BigDecimal price;

    DrinkSize(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

}
