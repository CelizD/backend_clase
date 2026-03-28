package com.GroupFutureSync.FutureSync.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerFutureSync {
    @GetMapping ("/hola")
    public String hola() {
        return "Hola, mundo!";
    }
}
