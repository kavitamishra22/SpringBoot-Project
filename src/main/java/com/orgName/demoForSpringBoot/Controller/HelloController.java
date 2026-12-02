package com.orgName.demoForSpringBoot.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public String sayHello (){
        return "Hi, Welcome to the new World of Java SpringBoot!!";
    }
}
