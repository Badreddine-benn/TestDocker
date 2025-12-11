package com.car.rental.app.api.controller;

import com.car.rental.app.api.model.ProductDTO;
import com.car.rental.app.api.model.mapper.ProductMapper;
import com.car.rental.app.domain.model.PriceType;
import com.car.rental.app.domain.model.Product;
import com.car.rental.app.domain.providedservice.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/product")
public class ProductController {
    /**
     * The mapper for {@link com.car.rental.app.api.model.ProductDTO}.
     */
    private final ProductMapper productMapper;
    /**
     * Domain service to manage product.
     */
    private final ProductService productService;

    public ProductController(ProductService productService, ProductMapper productMapper) {
        this.productService = productService;
        this.productMapper = productMapper;
    }

    @PostMapping("/add")
    public ResponseEntity<ProductDTO> createCheminCarriere(@RequestBody ProductDTO productDTO) {
        ProductDTO responseDto = productMapper.toProductDTO(
                productService.saveOrUpdateProduct(
                        productMapper.fromProductDTO(productDTO)));
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(product -> ResponseEntity.ok(productMapper.toProductDTO(product)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        List<ProductDTO> products = productService.getAllProducts().stream()
                .map(productMapper::toProductDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(products);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO) {
        if (!productService.getProductById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }

        productDTO.setId(id);
        Product product = productMapper.fromProductDTO(productDTO);
        Product updatedProduct = productService.saveOrUpdateProduct(product);
        return ResponseEntity.ok(productMapper.toProductDTO(updatedProduct));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        boolean deleted = productService.deleteProduct(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/by-price-type/{priceType}")
    public ResponseEntity<List<ProductDTO>> getProductsByPriceType(@PathVariable PriceType priceType) {
        List<ProductDTO> products = productService.getProductsByPriceType(priceType).stream()
                .map(productMapper::toProductDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(products);
    }

}
