package com.example.demo.controlador;

import com.example.demo.modelo.Usuario;
import com.example.demo.servicio.PagoService;
import com.example.demo.servicio.ProductoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Controller
public class AdminController {

    @Autowired
    private PagoService pagoService;

    @Autowired
    private ProductoService productoService;

    @GetMapping("/admin/bienvenida")
    public String bienvenidaAdmin(Model model, HttpSession session) {
        // Obtener el nombre del administrador desde la sesión
        Usuario usuarioAutenticado = (Usuario) session.getAttribute("usuarioAutenticado");
        if (usuarioAutenticado != null) {
            model.addAttribute("nombreAdmin", usuarioAutenticado.getNombre());
        } else {
            model.addAttribute("nombreAdmin", "Administrador");
        }

        // --- Datos para Gráficos ---

        // Gráfico de Ventas Diarias (últimos 7 días)
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(6); // Últimos 7 días incluyendo hoy
        Map<LocalDate, BigDecimal> salesByDay = pagoService.getTotalSalesByDay(startDate, endDate);
        model.addAttribute("salesByDay", salesByDay);

        // Gráfico de Ventas Mensuales (año actual)
        int currentYear = LocalDate.now().getYear();
        Map<Integer, BigDecimal> salesByMonth = pagoService.getTotalSalesByMonth(currentYear);
        model.addAttribute("salesByMonth", salesByMonth);

        // Gráfico de Productos Más Vendidos (top 5)
        List<Object[]> mostSoldProducts = pagoService.getMostSoldProducts(5);
        model.addAttribute("mostSoldProducts", mostSoldProducts);

        return "admin_bienvenida";
    }
}