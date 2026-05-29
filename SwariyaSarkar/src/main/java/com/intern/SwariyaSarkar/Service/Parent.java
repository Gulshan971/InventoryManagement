package com.intern.SwariyaSarkar.Service;

import org.springframework.stereotype.Component;

@Component //Declaring it as Bean for IoC
public class Parent {
    // private String name ;
   
    public String begin(){
        System.out.println("Independent class") ;
        return "Heelo" ;
    }
}
