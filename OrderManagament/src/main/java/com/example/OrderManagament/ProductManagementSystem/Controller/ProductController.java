package com.example.OrderManagament.ProductManagementSystem.Controller;

import com.example.OrderManagament.ProductManagementSystem.DTO.ProductRequest;
import com.example.OrderManagament.ProductManagementSystem.DTO.ProductResponse;
import com.example.OrderManagament.ProductManagementSystem.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    ProductService service;
    @PostMapping("/saveAdd")
    public ProductResponse saveNewPro(@RequestBody ProductRequest req){
        return  service.saveProduct(req);
    }
    @GetMapping ("getOneUser")
    public ProductResponse getById(@RequestParam Integer id) {
        return service.getProductById(id);
    }
    @GetMapping("/getAllPro")
    public List<ProductResponse> getAll() {
        return service.getAllProducts();
    }


    @PutMapping("/updatePro")
    public ProductResponse update(@RequestParam Integer id,
                                  @RequestBody ProductRequest request) {
        return service.updateProduct(id, request);
    }

}
