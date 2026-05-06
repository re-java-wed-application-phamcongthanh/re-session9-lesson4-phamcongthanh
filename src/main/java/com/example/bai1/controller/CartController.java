package com.example.bai1.controller;

import com.example.bai1.model.Product;
import com.example.bai1.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private com.example.bai1.repository.ProductRepository productRepository;

    @GetMapping("/")
    public String index(
            @CookieValue(value = "guest_name", required = false, defaultValue = "Khách lạ") String guestName,
            @CookieValue(value = "theme", required = false, defaultValue = "light") String theme,
            Model model) {
        
        String welcomeMessage = guestName.equals("Khách lạ") 
                ? "Chào khách lạ" 
                : "Chào mừng " + guestName + " trở lại!";
        
        model.addAttribute("welcomeMessage", welcomeMessage);
        model.addAttribute("theme", theme);
        model.addAttribute("products", productRepository.findAll());
        return "index";
    }

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme, jakarta.servlet.http.HttpServletResponse response) {
        jakarta.servlet.http.Cookie cookie = new jakarta.servlet.http.Cookie("theme", theme);
        cookie.setMaxAge(60 * 60 * 24 * 30); // 30 ngày
        cookie.setHttpOnly(true); // Chống XSS
        cookie.setPath("/"); // Áp dụng cho toàn bộ trang web
        response.addCookie(cookie);
        return "redirect:/";
    }

    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session) {
        Product product = productRepository.findById(productId);

        if (product != null) {
            cartService.addToCart(session, product);
        }

        // Chuyển hướng sang trang checkout
        return "redirect:/checkout";
    }

    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model) {
        List<Product> cart = cartService.getCart(session);

        if (cart.isEmpty()) {
            model.addAttribute("message", "Giỏ hàng của bạn đang trống!");
        } else {
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm trong giỏ hàng.");
            model.addAttribute("cart", cart);
        }

        return "checkout-page";
    }
}
