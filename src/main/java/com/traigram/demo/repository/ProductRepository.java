package com.traigram.demo.repository;

import com.traigram.demo.repository.entity.Product;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query(value = """
            SELECT * FROM product 
            WHERE name % :keyword 
            ORDER BY similarity(name, :keyword) DESC
            """, nativeQuery = true)
    List<Product> fuzzySearch(@Param("keyword") final String keyword);

}
