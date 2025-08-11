package com.translate.ml.Controller;
import java.util.Date;

import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.translate.ml.Model.ConsumerManager;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.SignatureException;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Controller
@RequestMapping("/f")
public class Otpcontroller 
{
	
	@Autowired
	ConsumerManager CM;

	@Autowired
	private JavaMailSender mailSender;


	@PostMapping("/sendotp")
	public String sendOtp(@RequestParam("email") String email,RedirectAttributes redirectAttributes) {
	  
	    String emailExists = CM.findEmail(email); // Method to validate email existence

	    if ("not_exist".equals(emailExists)) {
	    	redirectAttributes.addFlashAttribute("error", "No user associated with this email.");
	        return "redirect:/forgot-password";
	    } else if ("error".equals(emailExists)) {
	        redirectAttributes.addFlashAttribute("error", "An error occurred while validating the email. Please try again.");
	        return "redirect:/forgot-password";
	    }
	    
	    String jwtToken = generateJwtToken(email);

	    try {
	        sendEmail(email, jwtToken);  
	        redirectAttributes.addFlashAttribute("success", "A reset link has been sent to your email.");
	    } catch (MessagingException e) {
	        redirectAttributes.addFlashAttribute("error", "Failed to send Link, please try again.");
	    }

	    return "redirect:/forgot-password";

	}




	private String generateJwtToken(String email) {
	    String secretKey = "dh789uwuweuwehduedhdhwbdbwuebbeded";  // You can change this to something more secure

	    SecretKeySpec key = new SecretKeySpec(secretKey.getBytes(), SignatureAlgorithm.HS256.getJcaName());

	    String jwtToken = Jwts.builder()
	            .setSubject(email)  
	            .setIssuedAt(new Date())  
	            .setExpiration(new Date(System.currentTimeMillis() + 5 * 60 * 1000))  
	            .signWith(key)  
	            .compact();

	    return jwtToken;
	}
	private void sendEmail(String to, String jwtToken) throws MessagingException {
	    MimeMessage message = mailSender.createMimeMessage();
	    MimeMessageHelper helper = new MimeMessageHelper(message, true);  // true for multipart message
	    helper.setTo(to);
	    helper.setSubject("Reset Your Password");

	    // HTML content with a "Click Here" button and message about token expiration
	    String htmlContent = "<html>"
	            + "<body>"
	            + "<p>The link to reset your password is valid for 5 minutes.</p>"
	            + "<p>If you did not request a password reset, please ignore this email.</p>"
	            + "<a href='http://localhost:8080/forgot?token=" + jwtToken + "' "
	            + "style='background-color: #4CAF50; color: white; padding: 10px 20px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; border-radius: 5px;'>"
	            + "Click Here to Reset Your Password"
	            + "</a>"
	            + "</body>"
	            + "</html>";

	    // Set the HTML content in the email
	    helper.setText(htmlContent, true);  // true means this is HTML content

	    // Send the email
	    mailSender.send(message);
	}
	
	@PostMapping("/verifyotp")
	public String verifyToken(@RequestParam("token") String token, 
	                          @RequestParam("newPassword") String newPassword,
	                          RedirectAttributes redirectAttributes) {
	    try {
	        String secretKey = "dh789uwuweuwehduedhdhwbdbwuebbeded";  
	        SecretKeySpec key = new SecretKeySpec(secretKey.getBytes(), SignatureAlgorithm.HS256.getJcaName());

	        Claims claims = Jwts.parser()
	                .setSigningKey(key)  
	                .parseClaimsJws(token)
	                .getBody();

	        String email = claims.getSubject(); 
	        String result = CM.resetPass(email, newPassword);

	        if ("success".equals(result)) {
	            redirectAttributes.addFlashAttribute("success", "Password reset successfully. Please log in.");
	            return "redirect:/login";  // Redirect to login page on success
	        } else {
	            redirectAttributes.addFlashAttribute("error", "Failed to reset password. Please try again.");
	            return "redirect:/forgot-password";  // Redirect to forgot-password page on failure
	        }

	    } catch (ExpiredJwtException e) {
	        redirectAttributes.addFlashAttribute("error", "The link has expired. Please request a new password reset.");
	        return "redirect:/forgot-password";  // Redirect on expired token
	    } catch (SignatureException e) {
	        redirectAttributes.addFlashAttribute("error", "Invalid link. Please try again.");
	        return "redirect:/forgot-password";  // Redirect on invalid token
	    } catch (Exception e) {
	        redirectAttributes.addFlashAttribute("error", "Invalid or expired link. Please try again.");
	        return "redirect:/forgot-password";  // Redirect on generic error
	    }
	}

}
