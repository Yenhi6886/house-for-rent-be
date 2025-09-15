package com.example.be.dto.response;

import com.example.be.entity.User;

public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private UserInfo userInfo;

    public AuthResponse(String token, User user) {
        this.token = token;
        this.userInfo = new UserInfo(user);
    }

    public static class UserInfo {
        private Long id;
        private String username;
        private String phone;
        private String fullName;
        private String address;
        private String avatar;
        private String role;

        public UserInfo(User user) {
            this.id = user.getId();
            this.username = user.getUsername();
            this.phone = user.getPhone();
            this.fullName = user.getFullName();
            this.address = user.getAddress();
            this.avatar = user.getAvatar();
            this.role = user.getRole().name();
        }

        // Getters
        public Long getId() {
            return id;
        }

        public String getUsername() {
            return username;
        }

        public String getPhone() {
            return phone;
        }

        public String getFullName() {
            return fullName;
        }

        public String getAddress() {
            return address;
        }

        public String getAvatar() {
            return avatar;
        }

        public String getRole() {
            return role;
        }
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public UserInfo getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }
}
