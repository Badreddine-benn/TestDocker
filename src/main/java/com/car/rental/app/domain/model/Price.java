package com.car.rental.app.domain.model;

import lombok.Data;

@Data
public class Price {
    private Double amount;
    private PriceType type;
}
