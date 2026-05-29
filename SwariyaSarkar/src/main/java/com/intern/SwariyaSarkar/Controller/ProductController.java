package com.intern.SwariyaSarkar.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.intern.SwariyaSarkar.Model.Product;
import com.intern.SwariyaSarkar.Service.ProductService;

@RestController
public class ProductController {

    @Autowired
    private ProductService product ;

    @GetMapping("/product")
    public List<Product> materials(){
        ArrayList<Product> materials =  product.items() ;
        return materials ;
    }

    @RequestMapping("/product/{id}")
    public Product getById(@PathVariable int id){
        return product.findById(id) ;
    }

    @PostMapping("/add")
    public void addProduct(Product produt){
        Boolean resp = product.addItem(produt) ;
        if(!resp){
         System.out.println("Unable to connect");
        }
        System.out.println("Loaded into Database");
    }


}
