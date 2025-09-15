package com.example.be.dto.response;

import com.example.be.entity.User;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

public class UserDetailResponse {
    private Long id;
    private String avatar;
    private String username;
    private String fullName;
    private String phone;
    private boolean accountNonLocked;
    private BigDecimal totalSpent;
    private List<?> rentalHistory;

    public UserDetailResponse(User user) {
        this.id = user.getId();
        this.avatar = user.getAvatar();
        this.username = user.getUsername();
        this.fullName = user.getFullName();
        this.phone = user.getPhone();
        this.accountNonLocked = user.isAccountNonLocked();
        this.totalSpent = BigDecimal.ZERO; // Placeholder
        this.rentalHistory = Collections.emptyList(); // Placeholder
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isAccountNonLocked() {
        return accountNonLocked;
    }

    public void setAccountNonLocked(boolean accountNonLocked) {
        this.accountNonLocked = accountNonLocked;
    }

    public BigDecimal getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(BigDecimal totalSpent) {
        this.totalSpent = totalSpent;
    }

    public List<?> getRentalHistory() {
        return rentalHistory;
    }

    public void setRentalHistory(List<?> rentalHistory) {
        this.rentalHistory = rentalHistory;
    }
}