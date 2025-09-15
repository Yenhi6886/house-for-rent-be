# Test API Endpoints với curl

## 1. Đăng ký người dùng thường

```bash
curl -X POST http://localhost:8080/api/auth/register \
-H "Content-Type: application/json" \
-d '{
  "username": "testuser",
  "phone": "0123456789",
  "password": "password123",
  "confirmPassword": "password123"
}'
```

## 2. Đăng ký chủ nhà

```bash
curl -X POST http://localhost:8080/api/auth/register-host \
-H "Content-Type: application/json" \
-d '{
  "username": "testhost",
  "phone": "0987654321",
  "password": "password123",
  "confirmPassword": "password123"
}'
```

## 3. Đăng nhập

```bash
curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{
  "username": "testuser",
  "password": "password123"
}'
```

## 4. Lấy thông tin profile (cần token)

```bash
curl -X GET http://localhost:8080/api/auth/profile \
-H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## 5. Cập nhật profile

```bash
curl -X PUT http://localhost:8080/api/auth/profile \
-H "Authorization: Bearer YOUR_JWT_TOKEN" \
-H "Content-Type: application/json" \
-d '{
  "fullName": "Nguyen Van A",
  "address": "123 ABC Street",
  "phone": "0123456789"
}'
```

## 6. Thay đổi mật khẩu

```bash
curl -X PUT http://localhost:8080/api/auth/change-password \
-H "Authorization: Bearer YOUR_JWT_TOKEN" \
-H "Content-Type: application/json" \
-d '{
  "currentPassword": "password123",
  "newPassword": "newpass12",
  "confirmNewPassword": "newpass12"
}'
```

## 7. Đăng xuất

```bash
curl -X POST http://localhost:8080/api/auth/logout \
-H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## 8. Truy cập News Feed

```bash
curl -X GET http://localhost:8080/api/news/feed \
-H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## 9. Upload avatar

```bash
curl -X POST http://localhost:8080/api/upload/avatar \
-H "Authorization: Bearer YOUR_JWT_TOKEN" \
-F "file=@path/to/your/image.jpg"
```

## 10. Đăng nhập Google OAuth2

Truy cập trực tiếp: http://localhost:8080/oauth2/authorization/google

## 11. Đăng nhập Admin

```bash
curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{
  "username": "admin",
  "password": "admin123"
}'
```

## 12. Admin - Lấy danh sách tất cả người dùng

```bash
curl -X GET "http://localhost:8080/api/admin/users?page=0&size=10" \
-H "Authorization: Bearer YOUR_ADMIN_JWT_TOKEN"
```

## 13. Admin - Tìm kiếm người dùng theo username

```bash
curl -X GET "http://localhost:8080/api/admin/users/search?username=test" \
-H "Authorization: Bearer YOUR_ADMIN_JWT_TOKEN"
```

## 14. Admin - Tìm kiếm người dùng theo role

```bash
curl -X GET "http://localhost:8080/api/admin/users/search?role=HOST" \
-H "Authorization: Bearer YOUR_ADMIN_JWT_TOKEN"
```

## 15. Admin - Cập nhật quyền người dùng

```bash
curl -X PUT "http://localhost:8080/api/admin/users/1/role?role=HOST" \
-H "Authorization: Bearer YOUR_ADMIN_JWT_TOKEN"
```

## 16. Admin - Vô hiệu hóa/kích hoạt tài khoản

```bash
curl -X PUT "http://localhost:8080/api/admin/users/1/status?enabled=false" \
-H "Authorization: Bearer YOUR_ADMIN_JWT_TOKEN"
```

## 17. Admin - Xóa người dùng

```bash
curl -X DELETE "http://localhost:8080/api/admin/users/1" \
-H "Authorization: Bearer YOUR_ADMIN_JWT_TOKEN"
```

## 18. Admin - Xem thống kê hệ thống

```bash
curl -X GET http://localhost:8080/api/admin/stats \
-H "Authorization: Bearer YOUR_ADMIN_JWT_TOKEN"
```

## Test Cases

### Validation Tests

1. **Username trống hoặc không hợp lệ**
2. **Phone trống hoặc định dạng sai**
3. **Password không khớp**
4. **Username đã tồn tại**
5. **Phone đã tồn tại**
6. **Mật khẩu hiện tại sai khi đổi mật khẩu**
7. **Mật khẩu mới trùng mật khẩu cũ**

### Security Tests

1. **Truy cập endpoint cần auth mà không có token**
2. **Sử dụng token không hợp lệ**
3. **Sử dụng token hết hạn**

### Business Logic Tests

1. **Role USER vs HOST**
2. **OAuth2 flow**
3. **File upload validation**
