package com.example.bai1.service;

import com.example.bai1.model.Product;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CartService {
    private static final String CART_SESSION_KEY = "myCart";

    public List<Product> getCart(HttpSession session) {
        List<Product> cart = (List<Product>) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    public void addToCart(HttpSession session, Product product) {
        List<Product> cart = getCart(session);
        cart.add(product);
        // Lưu lại vào session (thực tế List là object reference nên session vẫn giữ tham chiếu, 
        // nhưng setAttribute lại là best practice để đảm bảo đồng bộ trong môi trường cluster)
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    public void clearCart(HttpSession session) {
        session.removeAttribute(CART_SESSION_KEY);
    }
}
