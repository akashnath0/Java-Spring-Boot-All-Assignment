package dev.akash._assignment.Controller;

import dev.akash._assignment.Entity.Product;
import dev.akash._assignment.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService service;

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {

        log.debug("Received request to create product : {}", product);

        return ResponseEntity.ok(service.createProduct(product));
    }

    @GetMapping
    public ResponseEntity<List<Product>> showAllProduct() {

        log.debug("Received request to fetch all products.");

        return ResponseEntity.ok(service.showAllProduct());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> showProductById(@PathVariable Integer id) {

        log.debug("Received request to fetch product with ID : {}", id);

        return ResponseEntity.ok(service.showProductById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProductById(@PathVariable Integer id,
                                                     @Valid @RequestBody Product product) {

        log.debug("Received request to update product with ID : {}", id);

        return ResponseEntity.ok(service.updateProductById(id, product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductById(@PathVariable Integer id) {

        log.debug("Received request to delete product with ID : {}", id);

        service.deleteProductById(id);

        return ResponseEntity.noContent().build();
    }
}