package com.alura.forohub.controller;

import com.alura.forohub.dto.DatosLogin;
import com.alura.forohub.security.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AuthController {

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public String login(@RequestBody DatosLogin datos){

        if(datos.usuario().equals("admin") && datos.password().equals("1234")){
            return tokenService.generarToken(datos.usuario());
        }

        throw new RuntimeException("Usuario o contraseña incorrectos");
    }
}