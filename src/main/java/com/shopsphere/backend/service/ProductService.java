package com.shopsphere.backend.service;

import com.shopsphere.backend.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    // Add Product
    Product addProduct(Product product);

    // Get All Products
    List<Product> getAllProducts();

    // Search Products
    List<Product> searchProducts(String keyword);

    // Get Product By Id
    Product getProductById(Long id);

    // Update Product
    Product updateProduct(Long id, Product product);

    // Delete Product
    void deleteProduct(Long id);

    // Pagination
    Page<Product> getProducts(Pageable pageable);
}