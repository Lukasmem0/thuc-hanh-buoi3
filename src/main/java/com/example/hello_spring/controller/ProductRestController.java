package com.example.hello_spring.controller;

import com.example.hello_spring.entity.Product;
import com.example.hello_spring.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/products")
public class ProductRestController {
    @Autowired
    private ProductRepository productRepository;

//    @GetMapping("say")
    @RequestMapping( method = RequestMethod.GET)
    public List<Product> getAllProducts() {
        List<Product> list = productRepository.findAll();
        return list;
    }
    @RequestMapping(method = RequestMethod.GET,path = "{id}")
    public Product getProductById(@PathVariable long id) {
        Product product = productRepository.findById(id).get();
        return product;
    }
@RequestMapping(method = RequestMethod.POST ,path = "{id}")
    public  Product createProduct(@RequestBody Product product) {
//        return productRepository.save(product);
       Product saveProduct= productRepository.save(product);
       return saveProduct;
    }
}
