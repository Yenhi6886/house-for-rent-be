package com.example.be.service;

import com.example.be.dto.request.ChangePasswordRequest;
import com.example.be.dto.request.LoginRequest;
import com.example.be.dto.request.RegisterRequest;
import com.example.be.dto.request.UpdateProfileRequest;
import com.example.be.dto.response.ApiResponse;
import com.example.be.dto.response.AuthResponse;
import com.example.be.entity.User;
import com.example.be.exception.BadRequestException;
import com.example.be.exception.ResourceNotFoundException;
import com.example.be.repository.UserRepository;
import com.example.be.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Transactional
    public ApiResponse<?> registerUser(RegisterRequest registerRequest) {
        // Kiểm tra username đã tồn tại
        if (userRepository.existsByUsername(registerRequest.getUsername())) {
            return ApiResponse.error("Username đã tồn tại. Vui lòng chọn username khác.");
        }

        // Kiểm tra số điện thoại đã tồn tại
        if (userRepository.existsByPhone(registerRequest.getPhone())) {
            return ApiResponse.error("Số điện thoại đã được sử dụng. Vui lòng sử dụng số điện thoại khác.");
        }

        // Tạo user mới
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPhone(registerRequest.getPhone());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setRole(registerRequest.isHost() ? User.Role.HOST : User.Role.USER);
        user.setAvatar("/images/default-avatar.png"); // Avatar mặc định

        userRepository.save(user);

        return ApiResponse.success("Đăng ký thành công! Vui lòng đăng nhập.");
    }

    public ApiResponse<AuthResponse> authenticateUser(LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()));

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = tokenProvider.generateToken(authentication);

            UserDetails userPrincipal = (UserDetails) authentication.getPrincipal();
            User user = userRepository.findByUsername(userPrincipal.getUsername())
                    .orElseThrow(() -> new ResourceNotFoundException("Người dùng không tồn tại"));

            AuthResponse authResponse = new AuthResponse(jwt, user);
            return ApiResponse.success("Đăng nhập thành công!", authResponse);

        } catch (BadCredentialsException e) {
            return ApiResponse.error("Thông tin đăng nhập không đúng. Vui lòng kiểm tra lại.");
        }
    }

    @Transactional
    public ApiResponse<?> updateProfile(String username, UpdateProfileRequest request) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Người dùng không tồn tại"));

        // Kiểm tra số điện thoại đã được sử dụng bởi user khác
        if (!user.getPhone().equals(request.getPhone()) &&
                userRepository.existsByPhone(request.getPhone())) {
            return ApiResponse.error("Số điện thoại đã được sử dụng bởi tài khoản khác.");
        }

        // Cập nhật thông tin
        if (request.getFullName() != null) {
            user.setFullName(request.getFullName());
        }
        if (request.getAddress() != null) {
            user.setAddress(request.getAddress());
        }
        if (request.getPhone() != null && !request.getPhone().isEmpty()) {
            user.setPhone(request.getPhone());
        }
        if (request.getAvatar() != null && !request.getAvatar().isEmpty()) {
            user.setAvatar(request.getAvatar());
        }

        userRepository.save(user);
        return ApiResponse.success("Cập nhật thông tin thành công!");
    }

    @Transactional
    public ApiResponse<?> changePassword(String username, ChangePasswordRequest request) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Người dùng không tồn tại"));

        // Kiểm tra mật khẩu hiện tại
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            return ApiResponse.error("Mật khẩu hiện tại không đúng.");
        }

        // Kiểm tra mật khẩu mới không được giống mật khẩu cũ
        if (passwordEncoder.matches(request.getNewPassword(), user.getPassword())) {
            return ApiResponse.error("Mật khẩu mới không được trùng với mật khẩu cũ.");
        }

        // Cập nhật mật khẩu
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        return ApiResponse.success("Thay đổi mật khẩu thành công!");
    }

    public ApiResponse<?> logout() {
        SecurityContextHolder.clearContext();
        return ApiResponse.success("Đăng xuất thành công!");
    }

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserDetails) {
            UserDetails userPrincipal = (UserDetails) authentication.getPrincipal();
            return userRepository.findByUsername(userPrincipal.getUsername())
                    .orElseThrow(() -> new ResourceNotFoundException("Người dùng không tồn tại"));
        }
        throw new BadRequestException("Không thể lấy thông tin người dùng hiện tại");
    }
}
