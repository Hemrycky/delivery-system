package io.github.hemrycky.delivery_system.entity;

import java.math.BigDecimal;

import io.github.hemrycky.delivery_system.enums.DrinkSize;
import io.github.hemrycky.delivery_system.enums.DrinkType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "drinks")
public class Drink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private DrinkSize size;

    @Enumerated(EnumType.STRING)
    private DrinkType type;

    private BigDecimal price;

    public Drink() {
    }

    public Drink(DrinkSize size, DrinkType type) {
        this.size = size;
        this.type = type;
        calculatePrice();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DrinkSize getSize() {
        return size;
    }

    public void setSize(DrinkSize size) {
        this.size = size;
        calculatePrice();
    }

    public DrinkType getType() {
        return type;
    }

    public void setType(DrinkType type) {
        this.type = type;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void calculatePrice() {
        this.price = size.getPrice();
    }

}
