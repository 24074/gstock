package com.supnum.gstock.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.supnum.gstock.model.Product;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p")
    List<Product> getMyProducts();

    @Query("SELECT p FROM Product p WHERE p.name = :name")
    Product getMyProductByName(@Param("name") String name);

}