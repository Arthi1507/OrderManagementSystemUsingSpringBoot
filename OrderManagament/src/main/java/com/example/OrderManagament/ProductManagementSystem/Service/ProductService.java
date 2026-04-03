package com.example.OrderManagament.ProductManagementSystem.Service;

import com.example.OrderManagament.ProductManagementSystem.DTO.ProductRequest;
import com.example.OrderManagament.ProductManagementSystem.DTO.ProductResponse;
import com.example.OrderManagament.ProductManagementSystem.Entity.Product;
import com.example.OrderManagament.ProductManagementSystem.Mapper.ProductMapper;
import com.example.OrderManagament.ProductManagementSystem.Repository.ProductRepository;
import com.example.OrderManagament.ProductManagementSystem.ServiceInterface.ProductServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements ProductServiceInterface {
    @Autowired
    ProductRepository repository;
    @Override
    public ProductResponse saveProduct(ProductRequest productsReq) {
        Product products= ProductMapper.toEntity(productsReq);
        Product saved=   repository.save(products);

        return ProductMapper.toDto(saved);
    }
    @Override
    public ProductResponse getProductById(Integer id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return ProductMapper.toDto(product);
    }
    @Override
    public List<ProductResponse> getAllProducts() {
        return repository.findAll()
                .stream()
                .map(ProductMapper::toDto)
                .toList();
    }
    @Override
    public ProductResponse updateProduct(Integer id, ProductRequest request) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());

        Product updated = repository.save(product);
        return ProductMapper.toDto(updated);
    }


}
