package com.example.be.dto.response;

import com.example.be.entity.User;

public class UserSummaryResponse {
    private Long id;
    private String fullName;
    private String phone;
    private boolean accountNonLocked;

    public UserSummaryResponse(User user) {
        this.id = user.getId();
        this.fullName = user.getFullName() != null && !user.getFullName().isEmpty() ? user.getFullName() : user.getUsername();
        this.phone = user.getPhone();
        this.accountNonLocked = user.isAccountNonLocked();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
}