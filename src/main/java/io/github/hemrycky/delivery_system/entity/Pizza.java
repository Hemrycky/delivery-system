package io.github.hemrycky.delivery_system.entity;

import java.math.BigDecimal;
import java.util.List;

import io.github.hemrycky.delivery_system.enums.PizzaCrust;
import io.github.hemrycky.delivery_system.enums.PizzaFlavor;
import io.github.hemrycky.delivery_system.enums.PizzaSize;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "pizzas")
public class Pizza {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PizzaFlavor flavor;

    @Enumerated(EnumType.STRING)
    private PizzaCrust crust;

    @Enumerated(EnumType.STRING)
    private PizzaSize size;

    private BigDecimal price;

    @ManyToMany(mappedBy = "pizzas")
    private List<Order> orders;

    public Pizza() {
    }

    public Pizza(PizzaFlavor flavor, PizzaCrust crust, PizzaSize size) {
        this.flavor = flavor;
        this.crust = crust;
        this.size = size;
        calculatePrice();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PizzaFlavor getFlavor() {
        return flavor;
    }

    public void setFlavor(PizzaFlavor flavor) {
        this.flavor = flavor;
    }

    public PizzaCrust getCrust() {
        return crust;
    }

    public void setCrust(PizzaCrust crust) {
        this.crust = crust;
    }

    public PizzaSize getSize() {
        return size;
    }

    public void setSize(PizzaSize size) {
        this.size = size;
        calculatePrice();
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void calculatePrice() {
        this.price = size.getPrice();
    }

}
