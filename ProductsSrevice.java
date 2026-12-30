package com.Victus.WebApp.Srevice;

import com.Victus.WebApp.Model.Product;
import com.Victus.WebApp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductsSrevice {

    @Autowired
    ProductRepo repo;

   // List<Product> products = new ArrayList<>(Arrays.asList(
     //       new Product(101,"iqoo Noe 6 ", 40000),
       //     new Product (102,"Boat800",200) ,
         //   new Product(103,"Laptop",35000)));

    public List<Product> getProduct(){
        return repo.findAll();


    }

    public Product getProductById(int prodId) {
        return repo.findById(prodId).orElse(new Product());
    }
    public void addProduct(Product prod){
        repo.save(prod);
    }

    public void updateProduct(Product prod) {
        repo.save(prod);
    }
    public void removeProducts(int prodId){

      repo.deleteById(prodId);

    }
}
