package com.example.cloud4cicd3;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hi-cicd")
    public String hi(){
        return "hi cicd";
    }

    @GetMapping("/hi2")
    public String hi2(){
        return "hi 2";
    }
}
