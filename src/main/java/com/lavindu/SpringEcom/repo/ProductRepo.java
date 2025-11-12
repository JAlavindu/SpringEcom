package com.lavindu.SpringEcom.repo;

import com.lavindu.SpringEcom.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepo extends JpaRepository<Product, Integer> {
    //List<Product> searchProducts(String keyword);
    // Additional query methods can be defined here if needed
    List<Product> findByNameContaining(String name);
}
