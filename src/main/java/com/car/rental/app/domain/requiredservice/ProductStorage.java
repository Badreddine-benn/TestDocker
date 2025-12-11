package com.car.rental.app.domain.requiredservice;

import com.car.rental.app.domain.model.PriceType;
import com.car.rental.app.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductStorage {

    /**
     * Updates a ProductItem based on the provided Product information.
     * <p>
     * If ProductItem already exists, it will be updated.
     * Otherwise, a new ProductItem will be created.
     *
     * @param product the Product information to be saved or updated
     * @return the saved or updated {@link Product} object
     */
    Product createOrUpdateProductItem(Product product);

    /**
     * Retrieves a product by its ID.
     *
     * @param id the ID of the product to retrieve
     * @return an Optional containing the product if found, or empty if not found
     */
    Optional<Product> findProductById(Long id);

    /**
     * Retrieves all products.
     *
     * @return a list of all products
     */
    List<Product> findAllProducts();

    /**
     * Deletes a product by its ID.
     *
     * @param id the ID of the product to delete
     * @return true if the product was deleted, false if it was not found
     */
    boolean deleteProductById(Long id);

    /**
     * Finds products that have a price of the specified type.
     *
     * @param priceType the type of price to search for
     * @return a list of products with the specified price type
     */
    List<Product> findProductsByPriceType(PriceType priceType);
}
