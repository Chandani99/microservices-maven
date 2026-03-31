package com.rcvgroup.product_service.controller;
import com.rcvgroup.product_service.dtos.ProductRequest;
import com.rcvgroup.product_service.dtos.ProductResponse;
import com.rcvgroup.product_service.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/add-product")
    public ResponseEntity<String> addProductHandler(@RequestBody ProductRequest productRequest){
        return new ResponseEntity<>(productService.addProduct(productRequest), HttpStatus.ACCEPTED);
    }
    @GetMapping("/get-all")
    public ResponseEntity<List<ProductResponse>> getAllProductHandler(){
        return new ResponseEntity<>(productService.getAllProduct(), HttpStatus.ACCEPTED);
    }
}
