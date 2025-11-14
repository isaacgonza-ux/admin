package com.example.admin.client;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;


    @FeignClient(name = "auth-service", url = "${auth.service.url}")
    public interface UsuarioClient {

    @GetMapping("/api/v1/usuarios")
    List<Map<String, Object>> getUsuarios(@RequestHeader("Authorization") String token);
    
    @GetMapping("/api/v1/usuarios/{id}")
    Map<String, Object> getUsuarioPorId(
            @PathVariable("id") Integer id,
            @RequestHeader("Authorization") String token
    );
    
    @DeleteMapping("/api/v1/usuarios/{id}")
    Map<String, String> eliminarUsuario(
            @PathVariable("id") Integer id,
            @RequestHeader("Authorization") String token
    );

    }

