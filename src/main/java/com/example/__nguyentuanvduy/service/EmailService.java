package com.example.__nguyentuanvduy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String to, String otp) {

        System.out.println("📧 Sending OTP to: " + to);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("ngtuanvuduy9@gmail.com"); // 🔥 BẮT BUỘC
        message.setTo(to);
        message.setSubject("Mã OTP đặt lại mật khẩu");
        message.setText(
                "Mã OTP của bạn là: " + otp +
                        "\n\nMã có hiệu lực trong 5 phút.");

        mailSender.send(message);

        System.out.println("✅ Mail sent");
    }
}
