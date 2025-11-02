package com.proyecto.carrito.controller;

import com.proyecto.carrito.service.CarritoService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

  private final CarritoService carritoService;
  public CarritoController(CarritoService carritoService) { this.carritoService = carritoService; }

  private String codUsr(HttpServletRequest req) {
    if (req.getCookies()!=null) {
      for (Cookie c : req.getCookies()) if ("codUsr".equals(c.getName())) return c.getValue();
    }
    throw new IllegalStateException("codUsr cookie no presente");
  }

  @GetMapping
  public String ver(Model model, HttpServletRequest req) {
    String cod = codUsr(req);
    model.addAttribute("items", carritoService.listar(cod));
    model.addAttribute("total", carritoService.total(cod));
    return "carrito";
  }

  @PostMapping("/agregar/{idProducto}")
  public String agregar(@PathVariable Long idProducto, @RequestParam(defaultValue="1") int cantidad, HttpServletRequest req) {
    carritoService.agregar(codUsr(req), idProducto, cantidad);
    return "redirect:/carrito";
  }

  @GetMapping("/vaciar")
  public String vaciar(HttpServletRequest req) {
    carritoService.vaciar(codUsr(req));
    return "redirect:/carrito";
  }

  @GetMapping("/eliminar/{idProducto}")
  public String eliminar(@PathVariable Long idProducto, HttpServletRequest req) {
    carritoService.eliminarItem(codUsr(req), idProducto);
    return "redirect:/carrito";
  }
    // Redirección al checkout
    @GetMapping("/checkout")
    public String checkout() {
        return "checkout";
    }
}
