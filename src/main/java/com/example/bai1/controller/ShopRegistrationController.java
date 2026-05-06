package com.example.bai1.controller;

import com.example.bai1.model.ShopRegistration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/shop-register")
@SessionAttributes("shopRegistration")
public class ShopRegistrationController {

    // Khởi tạo đối tượng trong Session nếu chưa có
    @ModelAttribute("shopRegistration")
    public ShopRegistration setupForm() {
        return new ShopRegistration();
    }

    // Bước 1: Thông tin cá nhân
    @GetMapping("/step1")
    public String showStep1(@ModelAttribute("shopRegistration") ShopRegistration registration) {
        return "registration/step1";
    }

    @PostMapping("/step1")
    public String processStep1(@ModelAttribute("shopRegistration") ShopRegistration registration) {
        return "redirect:/shop-register/step2";
    }

    // Bước 2: Thông tin gian hàng
    @GetMapping("/step2")
    public String showStep2(@ModelAttribute("shopRegistration") ShopRegistration registration) {
        return "registration/step2";
    }

    @PostMapping("/step2")
    public String processStep2(@ModelAttribute("shopRegistration") ShopRegistration registration) {
        return "redirect:/shop-register/step3";
    }

    // Bước 3: Xác nhận
    @GetMapping("/step3")
    public String showStep3(@ModelAttribute("shopRegistration") ShopRegistration registration) {
        return "registration/step3";
    }

    @PostMapping("/finish")
    public String finishRegistration(@ModelAttribute("shopRegistration") ShopRegistration registration, 
                                   SessionStatus sessionStatus, Model model) {
        // Logic lưu vào Database tại đây
        System.out.println("Lưu thành công shop: " + registration.getShopName());
        
        // Cần dọn dẹp bộ nhớ (giải quyết bẫy tràn RAM)
        sessionStatus.setComplete();
        
        model.addAttribute("message", "Chúc mừng! Bạn đã đăng ký thành công gian hàng: " + registration.getShopName());
        return "registration/success";
    }
}
