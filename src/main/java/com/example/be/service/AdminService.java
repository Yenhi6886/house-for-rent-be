package com.example.be.service;

import com.example.be.dto.response.HostSummaryResponse;
import com.example.be.dto.response.UserDetailResponse;
import com.example.be.dto.response.UserSummaryResponse;
import com.example.be.entity.User;
import com.example.be.exception.BadRequestException;
import com.example.be.exception.ResourceNotFoundException;
import com.example.be.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    public Page<UserSummaryResponse> getAllUsers(Pageable pageable) {
        Page<User> usersPage = userRepository.findAllByRoleIn(
                Arrays.asList(User.Role.USER, User.Role.HOST),
                pageable
        );
        return usersPage.map(UserSummaryResponse::new);
    }

    public UserDetailResponse getUserDetailsById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng với ID: " + userId));
        return new UserDetailResponse(user);
    }

    @Transactional
    public void toggleUserStatus(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng với ID: " + userId));
        user.setAccountNonLocked(!user.isAccountNonLocked());
        userRepository.save(user);
    }

    public Page<HostSummaryResponse> getAllHosts(Pageable pageable) {
        Page<User> hostsPage = userRepository.findAllByRole(User.Role.HOST, pageable);
        return hostsPage.map(HostSummaryResponse::new);
    }

    @Transactional
    public void approveHost(Long hostId) {
        User host = userRepository.findById(hostId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy chủ nhà với ID: " + hostId));
        if (host.getRole() != User.Role.HOST) {
            throw new BadRequestException("Tài khoản này không phải là chủ nhà.");
        }
        host.setHostStatus(User.HostStatus.APPROVED);
        userRepository.save(host);
    }

    @Transactional
    public void rejectHost(Long hostId) {
        User host = userRepository.findById(hostId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy chủ nhà với ID: " + hostId));
        if (host.getRole() != User.Role.HOST) {
            throw new BadRequestException("Tài khoản này không phải là chủ nhà.");
        }
        host.setHostStatus(User.HostStatus.REJECTED);
        userRepository.save(host);
    }

    @Transactional
    public void toggleHostLockStatus(Long hostId) {
        User host = userRepository.findById(hostId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy chủ nhà với ID: " + hostId));
        if (host.getRole() != User.Role.HOST) {
            throw new BadRequestException("Tài khoản này không phải là chủ nhà.");
        }
        host.setAccountNonLocked(!host.isAccountNonLocked());
        userRepository.save(host);
    }
}