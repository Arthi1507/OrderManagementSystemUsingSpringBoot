package com.example.OrderManagament.ProductManagementSystem.ServiceInterface;

import com.example.OrderManagament.ProductManagementSystem.DTO.ProductRequest;
import com.example.OrderManagament.ProductManagementSystem.DTO.ProductResponse;

import java.util.List;

public interface ProductServiceInterface {
    public ProductResponse saveProduct(ProductRequest productsReq);
    public ProductResponse getProductById(Integer id);
    public List<ProductResponse> getAllProducts();
    public ProductResponse updateProduct(Integer id, ProductRequest request);

}
