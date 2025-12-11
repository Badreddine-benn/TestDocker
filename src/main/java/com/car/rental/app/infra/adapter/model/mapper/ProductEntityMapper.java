package com.car.rental.app.infra.adapter.model.mapper;

import com.car.rental.app.domain.model.Product;
import com.car.rental.app.infra.adapter.model.ProductEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductEntityMapper {
    /**
     * Map {@link Product} to {@link ProductEntity}.
     *
     * @param contact contact
     * @return the mapped entity.
     */
    ProductEntity toEntity(Product contact);

    /**
     * Map {@link ProductEntity} to {@link Product}.
     *
     * @param contact
     * @return the mapped contact.
     */
    Product fromEntity(ProductEntity contact);
}
