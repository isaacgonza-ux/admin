package com.example.admin.client;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "producto-service", url = "${products.service.url}")
public interface ProductoClient {

    @GetMapping("/api/productos")
    List<Map<String, Object>> getProductos(@RequestHeader("Authorization") String token);
    
    @GetMapping("/api/productos/{id}")
    Map<String, Object> getProductoPorId(
            @PathVariable("id") Long id,
            @RequestHeader("Authorization") String token
    );

    @PostMapping("/api/productos")
    Map<String, Object> crearProducto(
            @RequestBody Map<String, Object> producto,
            @RequestHeader("Authorization") String token
    );
    
    @PutMapping("/api/productos/{id}")
    Map<String, Object> actualizarProducto(
            @PathVariable("id") Long id,
            @RequestBody Map<String, Object> producto,
            @RequestHeader("Authorization") String token
    );

    @DeleteMapping("/api/productos/{id}")
    void eliminarProducto(
            @PathVariable("id") Long id,
            @RequestHeader("Authorization") String token
    );
}