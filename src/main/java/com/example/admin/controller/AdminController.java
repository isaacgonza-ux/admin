package com.example.admin.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.admin.client.OrdenClient;
import com.example.admin.client.ProductoClient;
import com.example.admin.client.UsuarioClient;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {



    private final ProductoClient productoClient;
    private final UsuarioClient usuarioClient;
    private final OrdenClient ordenClient;


    
    // ============================================
    // ENDPOINTS DE PRODUCTOS
    // ============================================

    @GetMapping("/productos")
    public ResponseEntity<Map<String, Object>> productoPorId(
        @PathVariable Long id,
        @RequestHeader("Authorization") String token

    ){System.out.println("Admin -> Obteniendo producto ID:" + id);
     Map<String, Object> producto = productoClient.getProductoPorId(id, token);
        System.out.println("✅ Admin → Producto encontrado");
        return ResponseEntity.ok(producto);



    }


    @PostMapping("/productos")
    public ResponseEntity<Map<String, Object>> crearProducto(
            @RequestBody Map<String, Object> producto,
            @RequestHeader("Authorization") String token
    ) {
        System.out.println("🔵 Admin → Creando producto: " + producto.get("name"));
        Map<String, Object> created = productoClient.crearProducto(producto, token);
        System.out.println("✅ Admin → Producto creado");
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }


      @PutMapping("/productos/{id}")
    public ResponseEntity<Map<String, Object>> actualizarProducto(
            @PathVariable Long id,
            @RequestBody Map<String, Object> producto,
            @RequestHeader("Authorization") String token
    ) {
        System.out.println("🔵 Admin → Actualizando producto ID: " + id);
        Map<String, Object> updated = productoClient.actualizarProducto(id, producto, token);
        System.out.println("✅ Admin → Producto actualizado");
        return ResponseEntity.ok(updated);
    }


     @DeleteMapping("/productos/{id}")
    public ResponseEntity<Map<String, String>> eliminarProducto(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token
    ) {
        System.out.println("🔵 Admin → Eliminando producto ID: " + id);
        productoClient.eliminarProducto(id, token);
        System.out.println("✅ Admin → Producto eliminado");
        return ResponseEntity.ok(Map.of(
            "success", "true",
            "message", "Producto eliminado exitosamente"
        ));
    }



    
    // ============================================
    // ENDPOINTS DE USUARIOS
    // ============================================

   @GetMapping("/usuarios")
    public ResponseEntity<List<Map<String, Object>>> usuarios(
            @RequestHeader("Authorization") String token
    ) {
        System.out.println("🔵 Admin → Obteniendo usuarios");
        List<Map<String, Object>> usuarios = usuarioClient.getUsuarios(token);
        System.out.println("✅ Admin → Recibidos " + usuarios.size() + " usuarios");
        return ResponseEntity.ok(usuarios);
    }

      
    @GetMapping("/usuarios/{id}")
    public ResponseEntity<Map<String, Object>> usuarioPorId(
            @PathVariable Integer id,
            @RequestHeader("Authorization") String token
    ) {
        System.out.println("🔵 Admin → Obteniendo usuario ID: " + id);
        Map<String, Object> usuario = usuarioClient.getUsuarioPorId(id, token);
        System.out.println("✅ Admin → Usuario encontrado");
        return ResponseEntity.ok(usuario);
    }

    @DeleteMapping("/usuarios/{id}")
    public ResponseEntity<Map<String, String>> eliminarUsuario(
            @PathVariable Integer id,
            @RequestHeader("Authorization") String token
    ) {
        System.out.println("🔵 Admin → Eliminando usuario ID: " + id);
        Map<String, String> response = usuarioClient.eliminarUsuario(id, token);
        System.out.println("✅ Admin → Usuario eliminado");
        return ResponseEntity.ok(response);
    }


     // ============================================
    // ENDPOINTS DE ÓRDENES
    // ============================================

    @GetMapping("/ordenes")
    public ResponseEntity<List<Map<String, Object>>> ordenes(
            @RequestHeader("Authorization") String token
    ) {
        System.out.println("🔵 Admin → Obteniendo órdenes");
        List<Map<String, Object>> ordenes = ordenClient.getOrdenes(token);
        System.out.println("✅ Admin → Recibidas " + ordenes.size() + " órdenes");
        return ResponseEntity.ok(ordenes);
    }
    
    @GetMapping("/ordenes/{id}")
    public ResponseEntity<Map<String, Object>> ordenPorId(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token
    ) {
        System.out.println("🔵 Admin → Obteniendo orden ID: " + id);
        Map<String, Object> orden = ordenClient.getOrdenPorId(id, token);
        System.out.println("✅ Admin → Orden encontrada");
        return ResponseEntity.ok(orden);
    }
    
    @GetMapping("/ordenes/usuario/{userId}")
    public ResponseEntity<List<Map<String, Object>>> ordenesPorUsuario(
            @PathVariable Integer userId,
            @RequestHeader("Authorization") String token
    ) {
        System.out.println("🔵 Admin → Obteniendo órdenes del usuario: " + userId);
        List<Map<String, Object>> ordenes = ordenClient.getOrdenesPorUsuario(userId, token);
        System.out.println("✅ Admin → Usuario tiene " + ordenes.size() + " órdenes");
        return ResponseEntity.ok(ordenes);
    }
    
    @PatchMapping("/ordenes/{id}/estado")
    public ResponseEntity<Map<String, Object>> actualizarEstadoOrden(
            @PathVariable Long id,
            @RequestBody Map<String, String> estado,
            @RequestHeader("Authorization") String token
    ) {
        System.out.println("🔵 Admin → Actualizando estado de orden ID: " + id);
        Map<String, Object> updated = ordenClient.actualizarEstadoOrden(id, estado, token);
        System.out.println("✅ Admin → Estado actualizado");
        return ResponseEntity.ok(updated);
    }


     // ============================================
    // ENDPOINT DE DASHBOARD
    // ============================================

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> dashboard(
            @RequestHeader("Authorization") String token
    ) {
        System.out.println("🔵 Admin → Generando dashboard");
        
        Map<String, Object> dashboard = new HashMap<>();
        
        try {
            List<Map<String, Object>> usuarios = usuarioClient.getUsuarios(token);
            dashboard.put("totalUsuarios", usuarios.size());
            
            List<Map<String, Object>> productos = productoClient.getProductos(token);
            dashboard.put("totalProductos", productos.size());
            
            List<Map<String, Object>> ordenes = ordenClient.getOrdenes(token);
            dashboard.put("totalOrdenes", ordenes.size());
            
            dashboard.put("success", true);
            
            System.out.println("✅ Admin → Dashboard generado");
            
        } catch (Exception e) {
            System.err.println("❌ Admin → Error generando dashboard: " + e.getMessage());
            dashboard.put("success", false);
            dashboard.put("error", e.getMessage());
        }
        
        return ResponseEntity.ok(dashboard);
    }

     // ============================================
    // HEALTH CHECK
    // ============================================

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> health = new HashMap<>();
        health.put("service", "admin-service");
        health.put("status", "UP");
        return ResponseEntity.ok(health);
    }


}

    

