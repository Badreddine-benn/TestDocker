package com.car.rental.app.domain.model;

import lombok.Data;

import java.util.List;

@Data
public class Product {
    private Long id;
    private String name;
    private String description;
    private List<Price> prices;
}
