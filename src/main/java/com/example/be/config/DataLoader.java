package com.example.be.config;

import com.example.be.entity.User;
import com.example.be.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.Random;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Tạo tài khoản admin mặc định nếu chưa tồn tại
        if (!userRepository.existsByUsername("admin")) {
            // Tạo mật khẩu bảo mật ngẫu nhiên
            String securePassword = generateSecurePassword();

            User admin = new User();
            admin.setUsername("admin");
            admin.setPhone("0000000000"); // Số điện thoại system
            admin.setPassword(passwordEncoder.encode(securePassword));
            admin.setFullName("System Administrator");
            admin.setAddress("System");
            admin.setRole(User.Role.ADMIN);
            admin.setProvider(User.AuthProvider.LOCAL);
            admin.setAvatar("http://localhost:8080/images/default-avatar.png");

            userRepository.save(admin);

            // Hiển thị thông tin đăng nhập CHỈ 1 LẦN khi tạo
            System.out.println("\n" + "=".repeat(60));
            System.out.println("🔐 TÀI KHOẢN ADMIN ĐÃ ĐƯỢC TẠO - LƯU LẠI NGAY!");
            System.out.println("=".repeat(60));
            System.out.println("👤 Username: admin");
            System.out.println("🔑 Password: " + securePassword);
            System.out.println("=".repeat(60));
            System.out.println("⚠️  VUI LÒNG LƯU LẠI THÔNG TIN NÀY VÀ ĐỔI MẬT KHẨU SAU KHI ĐĂNG NHẬP!");
            System.out.println("=".repeat(60) + "\n");
        } else {
            System.out.println("\n✅ Tài khoản admin đã tồn tại.");
        }
    }

    private String generateSecurePassword() {
        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String symbols = "@#$%&*";

        String allChars = uppercase + lowercase + numbers + symbols;
        Random random = new Random();
        StringBuilder password = new StringBuilder();

        // Đảm bảo có ít nhất 1 ký tự từ mỗi loại
        password.append(uppercase.charAt(random.nextInt(uppercase.length())));
        password.append(lowercase.charAt(random.nextInt(lowercase.length())));
        password.append(numbers.charAt(random.nextInt(numbers.length())));
        password.append(symbols.charAt(random.nextInt(symbols.length())));

        // Thêm 8 ký tự ngẫu nhiên nữa để có tổng 12 ký tự
        for (int i = 4; i < 12; i++) {
            password.append(allChars.charAt(random.nextInt(allChars.length())));
        }

        // Xáo trộn thứ tự các ký tự
        for (int i = 0; i < password.length(); i++) {
            int j = random.nextInt(password.length());
            char temp = password.charAt(i);
            password.setCharAt(i, password.charAt(j));
            password.setCharAt(j, temp);
        }

        return password.toString();
    }
}
