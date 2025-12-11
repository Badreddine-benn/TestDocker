package com.car.rental.app.infra.adapter.repository;

import com.car.rental.app.domain.model.PriceType;
import com.car.rental.app.infra.adapter.model.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    /**
     * Finds products that have a price of the specified type.
     *
     * @param priceType the type of price to search for
     * @return a list of products with the specified price type
     */
    @Query("SELECT DISTINCT p FROM ProductEntity p JOIN p.prices price WHERE price.type = :priceType")
    List<ProductEntity> findByPriceType(@Param("priceType") PriceType priceType);
}