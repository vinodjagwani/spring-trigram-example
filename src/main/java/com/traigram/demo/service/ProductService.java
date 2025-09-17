package com.traigram.demo.service;

import com.traigram.demo.repository.ProductRepository;
import com.traigram.demo.repository.entity.Product;
import java.util.List;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class ProductService {

    ProductRepository repository;

    public List<Product> searchProducts(final String keyword) {
        log.info("Start applying fuzzy search with keyword {}", keyword);
        return repository.fuzzySearch(keyword);
    }
}
