package com.supnum.gstock.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.supnum.gstock.repository.ProductRepository;
import com.supnum.gstock.model.Product;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {

        return ProductRepository.findAll();

    }

}
