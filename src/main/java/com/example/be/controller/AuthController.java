package com.example.be.controller;

import com.example.be.dto.request.ChangePasswordRequest;
import com.example.be.dto.request.LoginRequest;
import com.example.be.dto.request.RegisterRequest;
import com.example.be.dto.request.UpdateProfileRequest;
import com.example.be.dto.response.ApiResponse;
import com.example.be.dto.response.AuthResponse;
import com.example.be.entity.User;
import com.example.be.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<?>> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
        ApiResponse<?> response = authService.registerUser(registerRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register-host")
    public ResponseEntity<ApiResponse<?>> registerHost(@Valid @RequestBody RegisterRequest registerRequest) {
        registerRequest.setHost(true);
        ApiResponse<?> response = authService.registerUser(registerRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        ApiResponse<AuthResponse> response = authService.authenticateUser(loginRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    @PreAuthorize("hasRole('USER') or hasRole('HOST') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> logoutUser() {
        ApiResponse<?> response = authService.logout();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/profile")
    @PreAuthorize("hasRole('USER') or hasRole('HOST') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<User>> getCurrentUser(Principal principal) {
        User currentUser = authService.getCurrentUser();
        return ResponseEntity.ok(ApiResponse.success("Lấy thông tin người dùng thành công", currentUser));
    }

    @PutMapping("/profile")
    @PreAuthorize("hasRole('USER') or hasRole('HOST') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> updateProfile(
            @Valid @RequestBody UpdateProfileRequest updateProfileRequest,
            Principal principal) {
        ApiResponse<?> response = authService.updateProfile(principal.getName(), updateProfileRequest);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/change-password")
    @PreAuthorize("hasRole('USER') or hasRole('HOST') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> changePassword(
            @Valid @RequestBody ChangePasswordRequest changePasswordRequest,
            Principal principal) {
        ApiResponse<?> response = authService.changePassword(principal.getName(), changePasswordRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/oauth2/success")
    public ResponseEntity<ApiResponse<?>> oauth2LoginSuccess() {
        return ResponseEntity.ok(ApiResponse.success("Đăng nhập Google thành công!"));
    }

    @GetMapping("/oauth2/error")
    public ResponseEntity<ApiResponse<?>> oauth2LoginError() {
        return ResponseEntity.badRequest().body(ApiResponse.error("Đăng nhập Google thất bại. Vui lòng thử lại."));
    }
}
