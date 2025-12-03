package org.uca.springcorelab3.controller;

import org.uca.springcorelab3.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public String getProduct(@PathVariable Long id) {
        return productService.getProductName(id);
    }

    @GetMapping("/{id}/info")
    public String getProductInfo(@PathVariable Long id,
                                 @RequestParam(defaultValue = "1000") int price) {
        return productService.getProductInfo(id, price);
    }
}