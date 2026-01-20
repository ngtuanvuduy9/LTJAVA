package com.example.__nguyentuanvduy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.example.__nguyentuanvduy.repository.UserRepository;
import com.example.__nguyentuanvduy.model.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.security.crypto.bcrypt.BCrypt;

@Service
public class ForgotPasswordService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    // ================= GỬI OTP =================
    public void sendOtp(String email) {

        if (!userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email không tồn tại");
        }

        // xóa OTP cũ
        jdbcTemplate.update(
                "DELETE FROM password_otp WHERE email = ?",
                email);

        // sinh OTP 6 số
        String otp = String.valueOf((int) (Math.random() * 900000) + 100000);
        LocalDateTime expiredAt = LocalDateTime.now().plusMinutes(5);

        jdbcTemplate.update(
                "INSERT INTO password_otp(email, otp, expired_at) VALUES (?, ?, ?)",
                email, otp, expiredAt);

        emailService.sendOtpEmail(email, otp);
    }

    // ================= RESET PASSWORD =================
    public void resetPasswordByOtp(String email, String otp, String newPassword) {

        List<Map<String, Object>> list = jdbcTemplate.queryForList(
                "SELECT * FROM password_otp WHERE email = ? AND otp = ? AND expired_at > NOW()",
                email, otp);

        if (list.isEmpty()) {
            throw new RuntimeException("OTP không hợp lệ hoặc đã hết hạn");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        user.setPassword(BCrypt.hashpw(newPassword, BCrypt.gensalt()));
        userRepository.save(user);

        jdbcTemplate.update(
                "DELETE FROM password_otp WHERE email = ?",
                email);
    }
}
