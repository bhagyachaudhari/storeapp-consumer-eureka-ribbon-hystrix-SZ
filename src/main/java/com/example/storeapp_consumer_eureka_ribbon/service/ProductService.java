package com.example.storeapp_consumer_eureka_ribbon.service;

import com.example.storeapp_consumer_eureka_ribbon.model.Product;
import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service(value = "product-service")
@Scope("singleton")
public class ProductService {

    @Autowired
    private RestTemplate restTemplate;
    @HystrixCommand(fallbackMethod = "fallbackGetProductById")
    public Product getProductById(Long id) {
        Product product = restTemplate.getForObject("http://product-service/products" + id, Product.class);
        return product;
    }

    public Product fallbackGetProductById(Long id) {
        Product product = new Product();
        return product;
    }
}
