package com.example.storeapp_consumer_eureka_ribbon.controller;

import com.example.storeapp_consumer_eureka_ribbon.model.Product;
import com.example.storeapp_consumer_eureka_ribbon.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@Scope("request")
public class ProductClientController {

    @Autowired
    @Qualifier("product-service")
    private ProductService productService;

    private static final Logger log = LoggerFactory.getLogger(ProductClientController.class);

    @GetMapping("/get-products/{id}")
    public Product getProductById(@PathVariable Long id) {
        log.debug("ID: " + id);
        Product product = productService.getProductById(id);
        return product;
    }
}
