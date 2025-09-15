package com.example.be.controller;

import com.example.be.dto.response.ApiResponse;
import com.example.be.dto.response.HostSummaryResponse;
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

    @GetMapping("/hosts")
    public ResponseEntity<ApiResponse<Page<HostSummaryResponse>>> getAllHosts(@PageableDefault(size = 10, sort = "createdAt") Pageable pageable) {
        Page<HostSummaryResponse> hosts = adminService.getAllHosts(pageable);
        return ResponseEntity.ok(ApiResponse.success("Lấy danh sách chủ nhà thành công", hosts));
    }

    @PutMapping("/hosts/{hostId}/approve")
    public ResponseEntity<ApiResponse<Void>> approveHost(@PathVariable Long hostId) {
        adminService.approveHost(hostId);
        return ResponseEntity.ok(ApiResponse.success("Duyệt chủ nhà thành công"));
    }

    @PutMapping("/hosts/{hostId}/reject")
    public ResponseEntity<ApiResponse<Void>> rejectHost(@PathVariable Long hostId) {
        adminService.rejectHost(hostId);
        return ResponseEntity.ok(ApiResponse.success("Từ chối chủ nhà thành công"));
    }

    @PutMapping("/hosts/{hostId}/toggle-lock")
    public ResponseEntity<ApiResponse<Void>> toggleHostLockStatus(@PathVariable Long hostId) {
        adminService.toggleHostLockStatus(hostId);
        return ResponseEntity.ok(ApiResponse.success("Thay đổi trạng thái khóa chủ nhà thành công"));
    }
}