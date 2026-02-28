package com.excepciones.curso.springboot_error.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {

    @GetMapping("/app")
    public String index() {
        Integer.parseInt("10x");
        return "ok 200";
    }

}
