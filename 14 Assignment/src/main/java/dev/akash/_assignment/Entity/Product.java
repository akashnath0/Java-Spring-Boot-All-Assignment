package dev.akash._assignment.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "product")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @NotBlank(message = "Product name cannot be blank")
    private String name;

    @Size(max = 500, message = "Description cannot exceed 500 characters.")
    private String description;

    @NotBlank(message = "SKU cannot be blank.")
    private String sku;

    @NotNull(message = "Price cannot be null.")
    @Positive(message = "Price must be a positive number.")
    private double price;

    @NotNull(message = "Quantity cannot be null.")
    @Min(value = 0, message = "Quantity must be zero or greater.")
    private Integer quantity;

    @NotNull(message = "Product status cannot be null.")
    @Enumerated(EnumType.STRING)
    private ProductStatus status;

}
