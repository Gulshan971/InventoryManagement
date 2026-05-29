package com.intern.SwariyaSarkar.Service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.intern.SwariyaSarkar.Model.Product ;

// import java.util.UUID;

@Service
public class ProductService {
    
   ArrayList<Product> inventory = new ArrayList<>() ;

    public ArrayList<Product> items(){
        inventory.add(new Product(1 , "Cake" , 400.0)) ;
        inventory.add(new Product(2, "Donut" , 48.5)) ;
        System.out.println(inventory.getFirst()) ;
        return inventory ;
    }

    public Product findById(int id){
        return inventory.stream()
               .filter(p -> p.getId() == id)
               .findFirst().orElseThrow(() -> new RuntimeException("No such id exist"));
    }
    
    public Boolean addItem(Product product){
        if(product.getId() <= 0) return false ;
        inventory.add(
            new Product(product.getId() , product.getName() , product.getPrice())
        ) ;
        return true ;
    }

}
