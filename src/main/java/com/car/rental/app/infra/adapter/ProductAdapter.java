package com.car.rental.app.infra.adapter;

import com.car.rental.app.domain.model.PriceType;
import com.car.rental.app.domain.model.Product;
import com.car.rental.app.domain.requiredservice.ProductStorage;
import com.car.rental.app.infra.adapter.model.ProductEntity;
import com.car.rental.app.infra.adapter.model.mapper.ProductEntityMapper;
import com.car.rental.app.infra.adapter.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Component
public class ProductAdapter implements ProductStorage {

    /**
     * Mapper for {@link ProductEntity} and {@link Product}.
     */
    private static final ProductEntityMapper PRODUCT_ENTITY_MAPPER = Mappers.getMapper(ProductEntityMapper.class);

    private final ProductRepository productRepository;

    public ProductAdapter(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    /**
     * @param product the product information to be saved or updated
     * @return saved product.
     */
    @Override
    @Transactional
    public Product createOrUpdateProductItem(Product product) {
        ProductEntity entity = PRODUCT_ENTITY_MAPPER.toEntity(product);
        ProductEntity savedEntity = productRepository.save(entity);
        return PRODUCT_ENTITY_MAPPER.fromEntity(savedEntity);
    }
    /**
     * @param id the ID of the product to retrieve
     * @return an Optional containing the product if found, or empty if not found
     */
    @Override
    @Transactional
    public Optional<Product> findProductById(Long id) {
        return productRepository.findById(id)
                .map(PRODUCT_ENTITY_MAPPER::fromEntity);
    }

    /**
     * @return a list of all products
     */
    @Override
    @Transactional
    public List<Product> findAllProducts() {
        return productRepository.findAll().stream()
                .map(PRODUCT_ENTITY_MAPPER::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * @param id the ID of the product to delete
     * @return true if the product was deleted, false if it was not found
     */
    @Override
    @Transactional
    public boolean deleteProductById(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * @param priceType the type of price to search for
     * @return a list of products with the specified price type
     */
    @Override
    @Transactional
    public List<Product> findProductsByPriceType(PriceType priceType) {
        return productRepository.findByPriceType(priceType).stream()
                .map(PRODUCT_ENTITY_MAPPER::fromEntity)
                .collect(Collectors.toList());
    }

}
