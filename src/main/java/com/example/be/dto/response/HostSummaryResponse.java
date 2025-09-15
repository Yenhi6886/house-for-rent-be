package com.example.be.dto.response;

import com.example.be.entity.User;

import java.math.BigDecimal;

public class HostSummaryResponse {

    private Long id;
    private String fullName;
    private String phone;
    private BigDecimal revenue;
    private int propertyCount;
    private boolean accountNonLocked;
    private String hostStatus;
    private String displayStatus; // Trạng thái hiển thị: "Đang hoạt động" hoặc "Khóa"
    private boolean canToggleLock; // Có thể khóa/mở khóa không
    private boolean canApprove; // Có thể duyệt không
    private boolean canReject; // Có thể từ chối không

    public HostSummaryResponse(User user) {
        this.id = user.getId();
        this.fullName = user.getFullName() != null && !user.getFullName().isEmpty() ? user.getFullName() : user.getUsername();
        this.phone = user.getPhone();
        this.revenue = BigDecimal.ZERO; // TODO: Tính toán từ bookings thực tế
        this.propertyCount = 0; // TODO: Đếm từ properties thực tế
        this.accountNonLocked = user.isAccountNonLocked();
        this.hostStatus = user.getHostStatus() != null ? user.getHostStatus().name() : null;

        // Thiết lập trạng thái hiển thị
        this.displayStatus = user.isAccountNonLocked() ? "Đang hoạt động" : "Khóa";

        // Xác định các hành động có thể thực hiện
        User.HostStatus status = user.getHostStatus();
        this.canToggleLock = true; // Admin luôn có thể khóa/mở khóa
        this.canApprove = (status == User.HostStatus.PENDING);
        this.canReject = (status == User.HostStatus.PENDING);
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

    public BigDecimal getRevenue() {
        return revenue;
    }

    public void setRevenue(BigDecimal revenue) {
        this.revenue = revenue;
    }

    public int getPropertyCount() {
        return propertyCount;
    }

    public void setPropertyCount(int propertyCount) {
        this.propertyCount = propertyCount;
    }

    public boolean isAccountNonLocked() {
        return accountNonLocked;
    }

    public void setAccountNonLocked(boolean accountNonLocked) {
        this.accountNonLocked = accountNonLocked;
    }

    public String getHostStatus() {
        return hostStatus;
    }

    public void setHostStatus(String hostStatus) {
        this.hostStatus = hostStatus;
    }

    public String getDisplayStatus() {
        return displayStatus;
    }

    public void setDisplayStatus(String displayStatus) {
        this.displayStatus = displayStatus;
    }

    public boolean isCanToggleLock() {
        return canToggleLock;
    }

    public void setCanToggleLock(boolean canToggleLock) {
        this.canToggleLock = canToggleLock;
    }

    public boolean isCanApprove() {
        return canApprove;
    }

    public void setCanApprove(boolean canApprove) {
        this.canApprove = canApprove;
    }

    public boolean isCanReject() {
        return canReject;
    }

    public void setCanReject(boolean canReject) {
        this.canReject = canReject;
    }
}