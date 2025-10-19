package com.messagequeue.hellorabbitmq;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloController {

    @GetMapping("/hello")
    public String hello(@RequestParam String q){
        return "Hello "+ q;
    }
}
