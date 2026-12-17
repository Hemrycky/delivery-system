package io.github.hemrycky.delivery_system.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    @Embedded
    private Address address;

    @ManyToMany
    @JoinTable(
        name = "order_pizzas",
        joinColumns = @JoinColumn(name = "order_id"),
        inverseJoinColumns = @JoinColumn(name = "pizza_id")
    )
    private List<Pizza> pizzas = new ArrayList<>();

    @ManyToMany
    @JoinTable(
        name = "order_drinks",
        joinColumns = @JoinColumn(name = "order_id"),
        inverseJoinColumns = @JoinColumn(name = "drink_id")
    )
    private List<Drink> drinks = new ArrayList<>();

    private BigDecimal total;

    public Order() {
    }

    public Order(String name, Address address, List<Pizza> pizzas, List<Drink> drinks) {
        this.name = name;
        this.address = address;
        this.pizzas = (pizzas == null) ? new ArrayList<>() : pizzas;
        this.drinks = (drinks == null) ? new ArrayList<>() : drinks;
        calculateTotal();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public List<Pizza> getPizzas() {
        return pizzas;
    }

    public void setPizzas(List<Pizza> pizzas) {
        this.pizzas = (pizzas == null) ? new ArrayList<>() : pizzas;
        calculateTotal();
    }

    public List<Drink> getDrinks() {
        return drinks;
    }

    public void setDrinks(List<Drink> drinks) {
        this.drinks = (drinks == null) ? new ArrayList<>() : drinks;
        calculateTotal();
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void calculateTotal() {
        BigDecimal pizzaTotal = pizzas.stream().map(p -> p.getPrice()).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal drinkTotal = drinks.stream().map(d -> d.getPrice()).reduce(BigDecimal.ZERO, BigDecimal::add);
        this.total = pizzaTotal.add(drinkTotal);
    }

}
