package com.example.__nguyentuanvduy.controller;

import com.example.__nguyentuanvduy.dto.ResetPasswordOtpRequest;
import com.example.__nguyentuanvduy.dto.SendOtpRequest;
import com.example.__nguyentuanvduy.dto.response.ApiResponse;
import com.example.__nguyentuanvduy.service.ForgotPasswordService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private ForgotPasswordService forgotPasswordService;

    // GỬI OTP
    @PostMapping("/forgot-password")
    public ResponseEntity<?> sendOtp(@RequestBody SendOtpRequest request) {
        forgotPasswordService.sendOtp(request.getEmail());
        return ResponseEntity.ok(
                ApiResponse.success(null, "Đã gửi OTP qua email"));
    }

    // RESET PASSWORD
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(
            @RequestBody ResetPasswordOtpRequest request) {

        forgotPasswordService.resetPasswordByOtp(
                request.getEmail(),
                request.getOtp(),
                request.getNewPassword());

        return ResponseEntity.ok(
                ApiResponse.success(null, "Đổi mật khẩu thành công"));
    }
}
