package com.example.app.product.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.app.product.model.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {
    @Query("""
        SELECT p FROM product_table p
        WHERE p.active = true
        AND (
            LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
    """)

    List<Product> searchProduct(String keyword); // created by jpa prebuilt


}
