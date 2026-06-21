package com.portfolio.nammatech.Service;

import com.portfolio.nammatech.Entity.OtpVerification;
import com.portfolio.nammatech.Repository.OtpVerificationRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class OtpService {

    private final OtpVerificationRepository otpVerificationRepository;
    private final JavaMailSender mailSender;

    @Value("${app.owner.email}")
    private String appOwnerEmail;

    @Value("${otp.expiry.minutes}")
    private int otpExpiryMinutes;

    @Transactional
    public void generateAndSendLoginOtp(String email, boolean isFirstLogin) {
        String otp = generateOtp();
        saveOtp(email, otp);
        if (isFirstLogin) {
            sendLoginOtpToOwner(email, otp);
        } else {
            sendLoginOtpToUser(email, otp);
        }
    }

    @Transactional
    public void generateAndSendForgotPasswordOtp(String email) {
        String otp = generateOtp();
        saveOtp(email, otp);
        sendForgotPasswordOtpToUser(email, otp);
    }

    @Transactional
    public boolean verifyOtp(String email, String otp) {
        OtpVerification otpVerification = otpVerificationRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("OTP not found for email: " + email));

        if (LocalDateTime.now().isAfter(otpVerification.getExpiresAt())) {
            otpVerificationRepository.deleteByEmail(email);
            throw new RuntimeException("OTP has expired. Please request a new one.");
        }

        if (!otpVerification.getOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP.");
        }

        otpVerification.setVerified(true);
        otpVerificationRepository.save(otpVerification);
        return true;
    }

    @Transactional
    public void deleteOtp(String email) {
        otpVerificationRepository.deleteByEmail(email);
    }

    private void saveOtp(String email, String otp) {
        otpVerificationRepository.findByEmail(email).ifPresent(existing -> {
            otpVerificationRepository.deleteByEmail(email);
            otpVerificationRepository.flush();
        });

        OtpVerification otpVerification = new OtpVerification();
        otpVerification.setEmail(email);
        otpVerification.setOtp(otp);
        otpVerification.setExpiresAt(LocalDateTime.now().plusMinutes(otpExpiryMinutes));
        otpVerification.setVerified(false);
        otpVerification.setCreatedAt(LocalDateTime.now());
        otpVerificationRepository.save(otpVerification);
    }

    private String generateOtp() {
        SecureRandom random = new SecureRandom();
        return String.valueOf(100000 + random.nextInt(900000));
    }

    private void sendLoginOtpToUser(String userEmail, String otp) {
        String subject = "Nammatech - Login OTP";
        String html = "<div style='font-family:Arial,sans-serif;max-width:600px;margin:auto;border:1px solid #e0e0e0;border-radius:8px;overflow:hidden'>"
                + "<div style='background:#1a1a2e;padding:24px;text-align:center'>"
                + "<h1 style='color:#ffffff;margin:0;font-size:28px'>Nammatech</h1>"
                + "<p style='color:#a0a0b0;margin:4px 0 0'>Portfolio Management Platform</p>"
                + "</div>"
                + "<div style='padding:32px'>"
                + "<h2 style='color:#1a1a2e;margin-top:0'>Your Login OTP</h2>"
                + "<p style='color:#444'>Use the OTP below to complete your login to Nammatech.</p>"
                + "<div style='background:#1a1a2e;border-radius:8px;padding:24px;text-align:center;margin:24px 0'>"
                + "<p style='color:#a0a0b0;margin:0 0 8px;font-size:14px'>One-Time Password</p>"
                + "<h1 style='color:#ffffff;letter-spacing:12px;margin:0;font-size:36px'>" + otp + "</h1>"
                + "<p style='color:#a0a0b0;margin:8px 0 0;font-size:12px'>Valid for " + otpExpiryMinutes + " minutes</p>"
                + "</div>"
                + "<p style='color:#888;font-size:13px'>If you did not attempt to login, please secure your account immediately.</p>"
                + "</div>"
                + "<div style='background:#f5f5f5;padding:16px;text-align:center'>"
                + "<p style='color:#aaa;font-size:12px;margin:0'>&copy; 2024 Nammatech. All rights reserved.</p>"
                + "</div>"
                + "</div>";
        sendHtmlEmail(userEmail, subject, html);
        log.info("Login OTP sent to user: {}", userEmail);
    }

    private void sendLoginOtpToOwner(String loginEmail, String otp) {
        String subject = "Nammatech - Login OTP Request";
        String html = "<div style='font-family:Arial,sans-serif;max-width:600px;margin:auto;border:1px solid #e0e0e0;border-radius:8px;overflow:hidden'>"
                + "<div style='background:#1a1a2e;padding:24px;text-align:center'>"
                + "<h1 style='color:#ffffff;margin:0;font-size:28px'>Nammatech</h1>"
                + "<p style='color:#a0a0b0;margin:4px 0 0'>Portfolio Management Platform</p>"
                + "</div>"
                + "<div style='padding:32px'>"
                + "<h2 style='color:#1a1a2e;margin-top:0'>Login OTP Request</h2>"
                + "<p style='color:#444'>A login attempt was made on the Nammatech platform.</p>"
                + "<table style='width:100%;background:#f5f5f5;border-radius:6px;padding:16px;margin:16px 0'>"
                + "<tr><td style='color:#666;padding:4px 0'>Requesting Email:</td><td style='color:#1a1a2e;font-weight:bold'>" + loginEmail + "</td></tr>"
                + "</table>"
                + "<div style='background:#1a1a2e;border-radius:8px;padding:24px;text-align:center;margin:24px 0'>"
                + "<p style='color:#a0a0b0;margin:0 0 8px;font-size:14px'>One-Time Password</p>"
                + "<h1 style='color:#ffffff;letter-spacing:12px;margin:0;font-size:36px'>" + otp + "</h1>"
                + "<p style='color:#a0a0b0;margin:8px 0 0;font-size:12px'>Valid for " + otpExpiryMinutes + " minutes</p>"
                + "</div>"
                + "<p style='color:#888;font-size:13px'>Share this OTP with the user to complete their login. If you did not receive this request, please ignore.</p>"
                + "</div>"
                + "<div style='background:#f5f5f5;padding:16px;text-align:center'>"
                + "<p style='color:#aaa;font-size:12px;margin:0'>&copy; 2024 Nammatech. All rights reserved.</p>"
                + "</div>"
                + "</div>";
        sendHtmlEmail(appOwnerEmail, subject, html);
        log.info("Login OTP sent to app owner for request from: {}", loginEmail);
    }

    private void sendForgotPasswordOtpToUser(String userEmail, String otp) {
        String subject = "Nammatech - Password Reset OTP";
        String html = "<div style='font-family:Arial,sans-serif;max-width:600px;margin:auto;border:1px solid #e0e0e0;border-radius:8px;overflow:hidden'>"
                + "<div style='background:#1a1a2e;padding:24px;text-align:center'>"
                + "<h1 style='color:#ffffff;margin:0;font-size:28px'>Nammatech</h1>"
                + "<p style='color:#a0a0b0;margin:4px 0 0'>Portfolio Management Platform</p>"
                + "</div>"
                + "<div style='padding:32px'>"
                + "<h2 style='color:#1a1a2e;margin-top:0'>Password Reset Request</h2>"
                + "<p style='color:#444'>We received a request to reset your password on Nammatech. Use the OTP below to proceed.</p>"
                + "<div style='background:#1a1a2e;border-radius:8px;padding:24px;text-align:center;margin:24px 0'>"
                + "<p style='color:#a0a0b0;margin:0 0 8px;font-size:14px'>One-Time Password</p>"
                + "<h1 style='color:#ffffff;letter-spacing:12px;margin:0;font-size:36px'>" + otp + "</h1>"
                + "<p style='color:#a0a0b0;margin:8px 0 0;font-size:12px'>Valid for " + otpExpiryMinutes + " minutes</p>"
                + "</div>"
                + "<p style='color:#888;font-size:13px'>If you did not request a password reset, please ignore this email. Your account remains secure.</p>"
                + "</div>"
                + "<div style='background:#f5f5f5;padding:16px;text-align:center'>"
                + "<p style='color:#aaa;font-size:12px;margin:0'>&copy; 2024 Nammatech. All rights reserved.</p>"
                + "</div>"
                + "</div>";
        sendHtmlEmail(userEmail, subject, html);
        log.info("Forgot password OTP sent to user: {}", userEmail);
    }

    private void sendHtmlEmail(String to, String subject, String html) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setFrom(appOwnerEmail);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(html, true);
            mailSender.send(message);
        } catch (MessagingException e) {
            log.error("Failed to send email to {}: {}", to, e.getMessage());
            throw new RuntimeException("Failed to send email: " + e.getMessage());
        }
    }
}
