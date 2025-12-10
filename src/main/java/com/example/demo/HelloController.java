package com.example.demo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @GetMapping
    public String status(){

        return "{\n" +
                "  \"app\": \"MyFirstSpringApp\",\n" +
                "  \"status\": \"running\",\n" +
                "  \"time\": \"2025-12-10T17:25:00\"\n" +
                "}\n";
    }
}
