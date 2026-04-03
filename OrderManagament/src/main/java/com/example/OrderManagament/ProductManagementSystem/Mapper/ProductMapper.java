package com.example.OrderManagament.ProductManagementSystem.Mapper;

import com.example.OrderManagament.ProductManagementSystem.DTO.ProductRequest;
import com.example.OrderManagament.ProductManagementSystem.DTO.ProductResponse;
import com.example.OrderManagament.ProductManagementSystem.Entity.Product;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ProductMapper {
    // Dto -> Entity
    public Product toEntity(ProductRequest dto) {
        Product products=new Product();
        products.setName(dto.getName());
        products.setPrice(dto.getPrice());
        products.setQuantity(dto.getQuantity());
        return  products;
    }
    // Entity -> Dto
    public ProductResponse toDto(Product products){
        ProductResponse productsRes=new ProductResponse();
        productsRes.setProductId(products.getProductId());
        productsRes.setName(products.getName());
        productsRes.setPrice(products.getPrice());
        productsRes.setQuantity(products.getQuantity());
        return  productsRes;
    }
}
