package com.proyecto.carrito.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.UUID;

@Component
public class CodUsrFilter extends OncePerRequestFilter {

  @Value("${app.cart.cookie-name}")
  private String cookieName;

  @Override
  protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
      throws ServletException, IOException {

    Cookie[] cookies = req.getCookies();
    boolean present = false;
    if (cookies != null) {
      present = Arrays.stream(cookies).anyMatch(c -> cookieName.equals(c.getName()));
    }
    if (!present) {
      Cookie c = new Cookie(cookieName, UUID.randomUUID().toString());
      c.setPath("/");
      c.setHttpOnly(true);
      c.setMaxAge(60 * 60 * 24 * 30); // 30 días
      res.addCookie(c);
    }
    chain.doFilter(req, res);
  }
}
