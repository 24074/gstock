package com.supnum.gstock.controller;

import com.supnum.gstock.model.Product;
import com.supnum.gstock.services.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")

public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Product> getAllProduct() {

        return productService.getAllProducts();

    }

    @GetMapping("/{name}")
    public Product getProductByName(@PathVariable String name) {

        return productService.getMyProduct(name);

    }

}