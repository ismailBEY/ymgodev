package com.example.cicd;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String index() {
        return "Merhaba! CI/CD Akışı OTOMATIK olarak güncellendi! Her şey yolunda.";
    }
}
