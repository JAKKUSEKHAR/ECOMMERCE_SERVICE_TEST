package com.example.productservice.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.productservice.dto.ProductRequestDTO;
import com.example.productservice.dto.ProductResponseDTO;

public interface ProductService {

    ProductResponseDTO createProduct(ProductRequestDTO dto);
    List<ProductResponseDTO> getAllProducts();
    ProductResponseDTO getProductById(Long id);
    ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto);
    void deleteProduct(Long id);
    Page<ProductResponseDTO> getProducts(int page, int size, String sortBy);
    List<ProductResponseDTO> searchByName(String name);
    List<ProductResponseDTO> getAvailableProducts();

    
}


