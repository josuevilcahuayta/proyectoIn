package com.example.demo.controlador;

import com.example.demo.modelo.Pago;
import com.example.demo.servicio.PasarelaPagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/pago")
public class PagoRestController {

    @Autowired
    private PasarelaPagoService pasarelaPagoService;

    /**
     * Endpoint para verificar el estado de un pago
     */
    @PostMapping("/verificar")
    public ResponseEntity<Map<String, Object>> verificarEstadoPago(
            @RequestParam("referencia") String referencia,
            @RequestParam("metodoPago") String metodoPago) {
        
        try {
            Pago.MetodoPago metodoPagoEnum = Pago.MetodoPago.valueOf(metodoPago.toLowerCase());
            Map<String, Object> resultado = pasarelaPagoService.verificarEstadoPago(referencia, metodoPagoEnum);
            
            if ((Boolean) resultado.get("exitoso")) {
                return ResponseEntity.ok(resultado);
            } else {
                return ResponseEntity.badRequest().body(resultado);
            }
            
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("exitoso", false);
            error.put("mensaje", "Error al verificar estado del pago: " + e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    /**
     * Endpoint para procesar un pago a través de la pasarela
     */
    @PostMapping("/procesar")
    public ResponseEntity<Map<String, Object>> procesarPago(
            @RequestParam("metodoPago") String metodoPago,
            @RequestParam("monto") String monto,
            @RequestParam("numeroBoleta") String numeroBoleta) {
        
        try {
            Pago.MetodoPago metodoPagoEnum = Pago.MetodoPago.valueOf(metodoPago.toLowerCase());
            java.math.BigDecimal montoDecimal = new java.math.BigDecimal(monto);
            
            Map<String, Object> resultado = pasarelaPagoService.procesarPago(metodoPagoEnum, montoDecimal, numeroBoleta);
            
            if ((Boolean) resultado.get("exitoso")) {
                return ResponseEntity.ok(resultado);
            } else {
                return ResponseEntity.badRequest().body(resultado);
            }
            
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("exitoso", false);
            error.put("mensaje", "Error al procesar el pago: " + e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    /**
     * Endpoint para obtener información de la pasarela de pago
     */
    @GetMapping("/info/{metodoPago}")
    public ResponseEntity<Map<String, Object>> obtenerInfoPasarela(
            @PathVariable("metodoPago") String metodoPago) {
        
        Map<String, Object> info = new HashMap<>();
        
        try {
            Pago.MetodoPago metodoPagoEnum = Pago.MetodoPago.valueOf(metodoPago.toLowerCase());
            
            switch (metodoPagoEnum) {
                case yape:
                    info.put("nombre", "Yape");
                    info.put("descripcion", "Pago móvil de BBVA");
                    info.put("logo", "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8a/Yape_logo.svg/2560px-Yape_logo.svg.png");
                    info.put("color", "#6B46C1");
                    info.put("telefono", "999 999 999");
                    break;
                case plin:
                    info.put("nombre", "Plin");
                    info.put("descripcion", "Pago móvil de Interbank");
                    info.put("logo", "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8a/Plin_logo.svg/2560px-Plin_logo.svg.png");
                    info.put("color", "#3B82F6");
                    info.put("telefono", "999 999 999");
                    break;
                case paypal:
                    info.put("nombre", "PayPal");
                    info.put("descripcion", "Pago electrónico internacional");
                    info.put("logo", "https://www.paypalobjects.com/webstatic/mktg/logo/pp_cc_mark_37x23.jpg");
                    info.put("color", "#0070BA");
                    info.put("url", "https://www.paypal.com");
                    break;
                default:
                    info.put("error", "Método de pago no soportado");
                    return ResponseEntity.badRequest().body(info);
            }
            
            info.put("exitoso", true);
            return ResponseEntity.ok(info);
            
        } catch (Exception e) {
            info.put("exitoso", false);
            info.put("mensaje", "Error al obtener información: " + e.getMessage());
            return ResponseEntity.badRequest().body(info);
        }
    }
} 