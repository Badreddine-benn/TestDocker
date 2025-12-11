package com.car.rental.app.domain.providedservice;

import com.car.rental.app.domain.model.PriceType;
import com.car.rental.app.domain.model.Product;
import com.car.rental.app.domain.requiredservice.ProductStorage;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    /**
     * Required service to request database.
     */
    private final ProductStorage productStorage;

    public ProductService(final ProductStorage productStorage) {
        this.productStorage = productStorage;
    }

    /**
     * Save product.
     *
     * @param product product information
     * @return saved product
     */
    public Product saveOrUpdateProduct(final Product product){
        // Check if address exists
        return productStorage.createOrUpdateProductItem(product);
    }

    /**
     * Retrieves a product by its ID.
     *
     * @param id the ID of the product to retrieve
     * @return an Optional containing the product if found, or empty if not found
     */
    public Optional<Product> getProductById(Long id) {
        return productStorage.findProductById(id);
    }

    /**
     * Retrieves all products.
     *
     * @return a list of all products
     */
    public List<Product> getAllProducts() {
        return productStorage.findAllProducts();
    }

    /**
     * Deletes a product by its ID.
     *
     * @param id the ID of the product to delete
     * @return true if the product was deleted, false if it was not found
     */
    public boolean deleteProduct(Long id) {
        return productStorage.deleteProductById(id);
    }

    /**
     * Finds products that have a price of the specified type.
     *
     * @param priceType the type of price to search for
     * @return a list of products with the specified price type
     */
    public List<Product> getProductsByPriceType(PriceType priceType) {
        return productStorage.findProductsByPriceType(priceType);
    }

}