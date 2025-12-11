package com.car.rental.app.api.model;

import com.car.rental.app.domain.model.PriceType;
import lombok.Data;

@Data
public class PriceDTO {
    private Double amount;
    private String type;
}
