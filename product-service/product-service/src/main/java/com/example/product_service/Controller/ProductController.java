package com.example.product_service.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

    @GetMapping("/products/hello")
    public String hello() {
        return "Hello from Product Service!!";
    }

    @GetMapping("/products")
    public List<String> getAllProducts(){
        return List.of("Laptop","Phone","Tablet");
    }

}
