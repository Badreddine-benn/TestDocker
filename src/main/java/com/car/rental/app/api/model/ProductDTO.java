package com.car.rental.app.api.model;

import lombok.Data;

import java.util.List;

@Data
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private List<PriceDTO> prices;
}
