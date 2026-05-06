package com.example.bai1.model;

import java.io.Serializable;

public class ShopRegistration implements Serializable {
    // Step 1: Personal Info
    private String fullName;
    private String email;
    private String phone;

    // Step 2: Shop Info
    private String shopName;
    private String shopAddress;
    private String businessType;

    public ShopRegistration() {}

    // Getters and Setters
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }
    public String getShopAddress() { return shopAddress; }
    public void setShopAddress(String shopAddress) { this.shopAddress = shopAddress; }
    public String getBusinessType() { return businessType; }
    public void setBusinessType(String businessType) { this.businessType = businessType; }

    @Override
    public String toString() {
        return "ShopRegistration{" +
                "fullName='" + fullName + '\'' +
                ", shopName='" + shopName + '\'' +
                '}';
    }
}
