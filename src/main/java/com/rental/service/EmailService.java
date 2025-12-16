package com.rental.service;

import com.rental.exception.ApiException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

//    public void sendVerificationEmail(String to, String code) {
//        try {
//            SimpleMailMessage mail = new SimpleMailMessage();
//            mail.setTo(to);
//            mail.setSubject("Email Verification");
//            mail.setText("Rental SpaceYour verification code is: /n" + code);
//            mailSender.send(mail);
//            log.info("Verification email sent to {}", to);
//        } catch (Exception ex) {
//            log.error("Error sending email", ex);
//            throw new ApiException("Failed to send email");
//        }
//    }


    public void sendVerificationEmail(String to, String code) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject("Verify Your Email - Rental Space");

            String htmlContent = """
                    <html>
                    <body style="font-family: Arial, sans-serif; background-color: #f9f9f9; padding: 20px;">
                        <div style="max-width: 600px; margin: auto; background-color: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
                            <h2 style="color: #2C3E50;">Welcome to <span style="color: #3498DB;">Rental Space</span></h2>
                            <p>Thank you for signing up! Please use the following code to verify your email address:</p>
                            <div style="font-size: 24px; font-weight: bold; background-color: #ecf0f1; padding: 10px; border-radius: 5px; text-align: center;">
                                %s
                            </div>
                            <p>If you didn’t request this, just ignore this email.</p>
                            <br>
                            <a href="https://www.rentalspace.com/login" style="display: inline-block; padding: 10px 20px; background-color: #3498DB; color: white; text-decoration: none; border-radius: 5px;">Go to Rental Space</a>
                            <p style="font-size: 12px; color: #7f8c8d; margin-top: 20px;">This email was sent by Rental Space. Please do not reply directly.</p>
                        </div>
                    </body>
                    </html>
                    """.formatted(code);

            helper.setText(htmlContent, true); // 'true' enables HTML

            mailSender.send(message);
            log.info("Verification email sent to {}", to);
        } catch (Exception ex) {
            log.error("Error sending email", ex);
            throw new ApiException("Failed to send email");
        }
    }
}

