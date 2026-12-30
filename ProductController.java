package com.Victus.WebApp.Controller;

import com.Victus.WebApp.Model.Product;
import com.Victus.WebApp.Srevice.ProductsSrevice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Provider;
import java.util.List;

@RestController
public class ProductController {
    @Autowired
    ProductsSrevice service;

    @GetMapping ("/products")
    public List<Product> getProducts(){
        return service.getProduct();
    }
    @GetMapping("product/{prodId}")
    public Product getProductById(@PathVariable int prodId){
        return service.getProductById(prodId);
    }
    @PostMapping("/products")
    public void addProducts(@RequestBody Product prod){
        System.out.println(prod);
         service.addProduct(prod);
    }
    @PutMapping("/products")
    public void updateProduct(@RequestBody Product prod){
        System.out.println("After update"+ prod);
        service.updateProduct(prod);
    }
    @DeleteMapping("/Products{prodId}")
    public void removeProduct(@PathVariable int prodId){
        service.removeProducts(prodId);


    }

}
