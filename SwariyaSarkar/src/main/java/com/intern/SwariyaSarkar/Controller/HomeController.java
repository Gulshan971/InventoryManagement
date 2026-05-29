package com.intern.SwariyaSarkar.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    @ResponseBody
    public String greet(){
        return "Khama Ghani" ;
    }

    @GetMapping("/about")
    public String info(){
        return "Swariya Seth ki jai" ;
    }

    
}
