package com.Victus.WebApp.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeCantroller {
    @RequestMapping("/")


    public String greet(){
        return "Wellcome to this world";
    }
    @RequestMapping("/about")
    public String about(){
        return "We Are on About Page Now ";
    }
}
