package com.proyecto.carrito.controller;

import com.proyecto.carrito.service.ProductoService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
  private final ProductoService productoService;
  public HomeController(ProductoService productoService) { this.productoService = productoService; }

  @GetMapping({"/", "/index"})
  public String index(Model model, HttpServletRequest req) {
    model.addAttribute("productos", productoService.listar());
    String codUsr = null;
    if (req.getCookies()!=null) {
      for (Cookie c : req.getCookies()) if ("codUsr".equals(c.getName())) codUsr = c.getValue();
    }
    model.addAttribute("codUsr", codUsr);
    return "index";
  }
}
