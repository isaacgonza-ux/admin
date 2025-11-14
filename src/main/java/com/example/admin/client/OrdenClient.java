package com.example.admin.client;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "orden-service", url = "${orders.service.url}")
public interface OrdenClient {

    @GetMapping("/api/ordenes")
    List<Map<String, Object>> getOrdenes(@RequestHeader("Authorization") String token);
    
    @GetMapping("/api/ordenes/{id}")
    Map<String, Object> getOrdenPorId(
            @PathVariable("id") Long id,
            @RequestHeader("Authorization") String token
    );
    
    @GetMapping("/api/ordenes/usuario/{userId}")
    List<Map<String, Object>> getOrdenesPorUsuario(
            @PathVariable("userId") Integer userId,
            @RequestHeader("Authorization") String token
    );
    
    @PatchMapping("/api/ordenes/{id}/estado")
    Map<String, Object> actualizarEstadoOrden(
            @PathVariable("id") Long id,
            @RequestBody Map<String, String> estado,
            @RequestHeader("Authorization") String token
    );
}
