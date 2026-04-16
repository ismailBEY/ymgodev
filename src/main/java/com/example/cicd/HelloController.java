package com.example.cicd;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String index() {
        return "Harika Fatih! Kod değiştirildi, GitHub'a push edildi ve Jenkins bunu otomatik olarak Docker'a yükledi! Görev Başarılı! \uD83D\uDE80";
    }
}
