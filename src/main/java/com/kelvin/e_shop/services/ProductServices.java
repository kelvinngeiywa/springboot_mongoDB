package com.kelvin.e_shop.services;

import com.kelvin.e_shop.entities.Product;
import com.kelvin.e_shop.entities.dtos.CreateProduct;
import com.kelvin.e_shop.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServices {
    private final ProductRepository productRepository;

    public Product Addproduct(CreateProduct addProduct){

        Product newProduct= new Product();
        newProduct.setTitle(addProduct.title());
        newProduct.setCurrency(addProduct.currency());
        newProduct.setPrice(addProduct.price());
        newProduct.setDescription(addProduct.description());
        newProduct.setInStock(addProduct.inStock());

        return productRepository.save(newProduct);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product findProductById(String productId){
        return productRepository.findById(productId).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found")
        );
    }

    public Product updateProduct(String productId,CreateProduct updateProduct){
        var product= productRepository.findProductById(productId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found") );

        product.setTitle(updateProduct.title());
        product.setCurrency(updateProduct.currency());
        product.setPrice(updateProduct.price());
        product.setDescription(updateProduct.description());
        product.setInStock(updateProduct.inStock());

        productRepository.save(product);

        return product;
    }

    public String deleteProduct(String productId){
        var product= productRepository.findProductById(productId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found") );

        productRepository.delete(product);
        return "Product deleted";
    }
}
