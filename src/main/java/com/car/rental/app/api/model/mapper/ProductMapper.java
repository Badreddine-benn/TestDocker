package com.car.rental.app.api.model.mapper;

import com.car.rental.app.api.model.ProductDTO;
import com.car.rental.app.domain.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    /**
     * Convert the Product (domain) to ProductDTO (API).
     *
     * @param product business object.
     * @return DTO exposed to API.
     */
    ProductDTO toProductDTO(Product product);

    /**
     * Convert the ProductDTO (API) to Product (domain).
     *
     * @param productDTO the DTO.
     * @return Product business object.
     */
    Product fromProductDTO(ProductDTO productDTO);
}
