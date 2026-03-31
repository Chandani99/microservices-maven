package com.rcvgroup.product_service.service;

import com.rcvgroup.product_service.dtos.ProductRequest;
import com.rcvgroup.product_service.dtos.ProductResponse;
import com.rcvgroup.product_service.entity.Product;
import com.rcvgroup.product_service.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public String addProduct(ProductRequest productRequest){
        Product product = Product.builder()
                .name(productRequest.getName())
                .descriptio(productRequest.getDescriptio())
                .price(productRequest.getPrice())
                .build();
        Product p = productRepository.save(product);
        log.info("The product id: {} is saved", p.getId());
        return "product saved";
    }

    public List<ProductResponse> getAllProduct(){
        List<ProductResponse> allProducts = productRepository.findAll().stream().map(product->mapToProductResponse(product)).toList();
       return allProducts;
    }

    private ProductResponse mapToProductResponse(Product product) {
         ProductResponse productResponse = ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .descriptio(product.getDescriptio())
                .price(product.getPrice())
                .build();
        return productResponse;
    }
}
