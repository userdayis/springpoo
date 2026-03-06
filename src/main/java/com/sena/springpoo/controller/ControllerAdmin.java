package com.sena.springpoo.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerAdmin {
@PostMapping

    public String metodoPOST(){
    return "estoy en METODO POST";
    }
@GetMapping
    public String metodoGET(){
    return "estoy en METODO GET";
    }

}
