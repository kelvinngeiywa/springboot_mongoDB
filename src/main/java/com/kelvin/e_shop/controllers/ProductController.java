package com.kelvin.e_shop.controllers;

import com.kelvin.e_shop.entities.Product;
import com.kelvin.e_shop.entities.dtos.CreateProduct;
import com.kelvin.e_shop.services.ProductServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductServices productServices;

    @PostMapping("/create-products")
    public ResponseEntity<Product> addProduct(@RequestBody CreateProduct createProduct){
        var results= productServices.Addproduct(createProduct);
        return ResponseEntity.status(HttpStatus.CREATED).body(results);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Product>> getAllproducts(){
        var results= productServices.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(results);

    }

    @GetMapping("/id/{productId}")
    public ResponseEntity<Product> findProductById(@PathVariable String productId){
        var results= productServices.findProductById(productId);
        return ResponseEntity.status(HttpStatus.OK).body(results);
    }

    @PutMapping("/update/{productId}")
    public ResponseEntity<Product> updateProduct(@PathVariable String productId,@RequestBody CreateProduct updateProduct){
        var results= productServices.updateProduct(productId,updateProduct);
        return ResponseEntity.status(HttpStatus.OK).body(results);

    }

    @DeleteMapping("/delete/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable String productId){
        var results= productServices.deleteProduct(productId);
        return ResponseEntity.status(HttpStatus.OK).body(results);

    }
}
