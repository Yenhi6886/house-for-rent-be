package com.example.be.controller;

import com.example.be.dto.response.ApiResponse;
import com.example.be.dto.response.UserDetailResponse;
import com.example.be.dto.response.UserSummaryResponse;
import com.example.be.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*", maxAge = 3600)
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<Page<UserSummaryResponse>>> getAllUsers(@PageableDefault(size = 10, sort = "createdAt") Pageable pageable) {
        Page<UserSummaryResponse> users = adminService.getAllUsers(pageable);
        return ResponseEntity.ok(ApiResponse.success("Lấy danh sách người dùng thành công", users));
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<ApiResponse<UserDetailResponse>> getUserDetails(@PathVariable Long userId) {
        UserDetailResponse user = adminService.getUserDetailsById(userId);
        return ResponseEntity.ok(ApiResponse.success("Lấy chi tiết người dùng thành công", user));
    }

    @PutMapping("/users/{userId}/toggle-lock")
    public ResponseEntity<ApiResponse<Void>> toggleUserLockStatus(@PathVariable Long userId) {
        adminService.toggleUserStatus(userId);
        return ResponseEntity.ok(ApiResponse.success("Thay đổi trạng thái tài khoản thành công"));
    }
}