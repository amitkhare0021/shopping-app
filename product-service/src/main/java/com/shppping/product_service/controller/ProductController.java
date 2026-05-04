package com.shppping.product_service.controller;

import com.shppping.product_service.dto.ProductResponseDto;
import com.shppping.product_service.dto.ProductSearchDto;
import com.shppping.product_service.entity.ProductEntity;
import com.shppping.product_service.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;


    @PostMapping
    public ResponseEntity<ProductEntity> saveProduct(@RequestBody ProductEntity user){
        ProductEntity productEntity = productService.saveProduct(user);
        return  ResponseEntity.ok(productEntity);
    }


    @GetMapping
    public ResponseEntity<ProductEntity> getProductById(@RequestParam String id){
        ProductEntity response = productService.getProductById(id);
        return ResponseEntity.ok(response);
    }


    @PostMapping("/search")
    public ResponseEntity<ProductResponseDto> search(@RequestBody ProductSearchDto productSearchDto){
    ProductResponseDto response = productService.search(productSearchDto);
        return ResponseEntity.ok(response);

    }


    @DeleteMapping
    public ResponseEntity<Void> deleteProductById(@RequestParam String id){
        productService.deleteProductById(id);
        return ResponseEntity.ok(null);
    }



    @PutMapping
    public ResponseEntity<ProductEntity> updateProduct(@RequestParam ProductEntity product){
        ProductEntity response =   productService.updateProduct(product);
        return ResponseEntity.ok(response);
    }
}
