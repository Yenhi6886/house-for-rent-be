# Backend API Documentation

## Tổng quan

Đây là backend API cho hệ thống đăng ký/đăng nhập với SpringBoot, hỗ trợ cả người dùng thường và chủ nhà.

## Các tính năng chính

### 1. Đăng ký tài khoản

**Endpoint:** `POST /api/auth/register`

**Request Body:**

```json
{
  "username": "user123",
  "phone": "0123456789",
  "password": "password123",
  "confirmPassword": "password123"
}
```

**Đăng ký làm chủ nhà:**
**Endpoint:** `POST /api/auth/register-host`

### 2. Đăng nhập

**Endpoint:** `POST /api/auth/login`

**Request Body:**

```json
{
  "username": "user123",
  "password": "password123"
}
```

### 3. Cập nhật profile

**Endpoint:** `PUT /api/auth/profile`
**Headers:** `Authorization: Bearer <token>`

**Request Body:**

```json
{
  "fullName": "Nguyễn Văn A",
  "address": "123 Đường ABC",
  "phone": "0987654321",
  "avatar": "http://example.com/avatar.jpg"
}
```

### 4. Thay đổi mật khẩu

**Endpoint:** `PUT /api/auth/change-password`
**Headers:** `Authorization: Bearer <token>`

**Request Body:**

```json
{
  "currentPassword": "oldpass",
  "newPassword": "newpass",
  "confirmNewPassword": "newpass"
}
```

### 5. Đăng xuất

**Endpoint:** `POST /api/auth/logout`
**Headers:** `Authorization: Bearer <token>`

### 6. Lấy thông tin profile

**Endpoint:** `GET /api/auth/profile`
**Headers:** `Authorization: Bearer <token>`

### 7. Đăng nhập Google OAuth2

**URL:** `http://localhost:8080/oauth2/authorization/google`

### 8. News Feed

**Endpoint:** `GET /api/news/feed`
**Headers:** `Authorization: Bearer <token>`

## Validation Rules

### Username

- Không được để trống
- Từ 3-50 ký tự
- Chỉ chứa chữ cái, số và dấu gạch dưới
- Phải là duy nhất

### Password (Đăng ký)

- Từ 6-32 ký tự
- Password và confirmPassword phải khớp

### Password (Thay đổi)

- Từ 6-8 ký tự
- Mật khẩu mới không được trùng với mật khẩu cũ

### Phone

- 10-11 chữ số
- Phải là duy nhất

### Full Name

- Tối đa 100 ký tự
- Chỉ chứa chữ cái và khoảng trắng

### Address

- Tối đa 200 ký tự

## Roles

- **USER**: Người dùng thường
- **HOST**: Chủ nhà
- **ADMIN**: Quản trị viên

## Response Format

```json
{
    "success": true,
    "message": "Thông báo",
    "data": {...}
}
```

## Setup Database

1. Tạo database MySQL tên `be_database`
2. Cập nhật thông tin kết nối trong `application.properties`
3. Database sẽ được tạo tự động khi chạy ứng dụng

## Setup OAuth2 Google

1. Tạo Google Cloud Console project
2. Enable Google+ API
3. Tạo OAuth2 credentials
4. Cập nhật `client-id` và `client-secret` trong `application.properties`

## Avatar mặc định

- File avatar mặc định được đặt tại: `/src/main/resources/static/images/default-avatar.png`
- URL truy cập: `http://localhost:8080/images/default-avatar.png`

## Chạy ứng dụng

```bash
./gradlew bootRun
```

Ứng dụng sẽ chạy tại: http://localhost:8080
