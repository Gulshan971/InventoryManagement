package com.intern.SwariyaSarkar.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Student {
    // Dependency Injection 
    @Autowired
    private Parent parent ;
    
    // Rest API
    @GetMapping("/hi")
    public String dependency(){
    return parent.begin();
    }
    
}
