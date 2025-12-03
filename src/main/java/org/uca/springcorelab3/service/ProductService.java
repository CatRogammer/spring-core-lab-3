package org.uca.springcorelab3.service;

import org.uca.springcorelab3.config.DiscountPolicy;
import org.uca.springcorelab3.repository.InMemoryProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final InMemoryProductRepository productRepository;
    private final DiscountPolicy discountPolicy;

    public ProductService(InMemoryProductRepository productRepository,
                          DiscountPolicy discountPolicy) {
        this.productRepository = productRepository;
        this.discountPolicy = discountPolicy;
    }

    public String getProductName(Long id) {
        return productRepository.findNameById(id);
    }

    public String getProductInfo(Long id, int originalPrice) {
        String name = productRepository.findNameById(id);
        if (name == null) {
            return "Product not found";
        }
        int discountedPrice = discountPolicy.apply(originalPrice);
        return String.format("%s - Original: %d, Discounted: %d", name, originalPrice, discountedPrice);
    }
}