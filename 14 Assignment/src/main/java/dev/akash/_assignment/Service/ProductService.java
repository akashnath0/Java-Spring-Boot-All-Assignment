package dev.akash._assignment.Service;

import dev.akash._assignment.Entity.Product;
import dev.akash._assignment.Exception.InvalidSkuFormatException;
import dev.akash._assignment.Exception.ProductNotFoundException;
import dev.akash._assignment.Exception.SkuAlreadyExistsException;
import dev.akash._assignment.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository repository;

    private static final String SKU_PATTERN = "^SKU-[A-Za-z0-9]{8}$";

    // Create Product
    public Product createProduct(Product product) {

        log.debug("Received request to create product: {}", product);

        if (!product.getSku().matches(SKU_PATTERN)) {
            throw new InvalidSkuFormatException("SKU must be in the format SKU-XXXXXXXX");
        }

        if (repository.existsBySku(product.getSku())) {
            throw new SkuAlreadyExistsException("SKU already exists.");
        }

        Product savedProduct = repository.save(product);

        log.info("Product created with ID: {} and SKU: {}",
                savedProduct.getId(), savedProduct.getSku());

        return savedProduct;
    }

    // Get All Products
    public List<Product> showAllProduct() {

        List<Product> products = repository.findAll();

        log.info("{} products fetched successfully.", products.size());

        return products;
    }

    // Get Product By ID
    public Product showProductById(Integer id) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with ID: " + id));

        log.info("Product fetched successfully with ID: {}", id);

        return product;
    }

    // Update Product
    public Product updateProductById(Integer id, Product product) {

        Product existingProduct = repository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with ID: " + id));

        // SKU cannot be changed
        if (!existingProduct.getSku().equals(product.getSku())) {
            throw new InvalidSkuFormatException("SKU cannot be changed.");
        }

        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setStatus(product.getStatus());

        Product updatedProduct = repository.save(existingProduct);

        log.info("Product updated successfully with ID: {}", id);

        return updatedProduct;
    }

    // Delete Product
    public void deleteProductById(Integer id) {

        Product existingProduct = repository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with ID: " + id));

        repository.delete(existingProduct);

        log.info("Product deleted successfully with ID: {}", id);
    }
}