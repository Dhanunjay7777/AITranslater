package com.translate.ml.Controller;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Base64;
//import java.util.Base64;
//import java.nio.charset.StandardCharsets;
//import java.security.SecureRandom;
//import java.time.Instant;
//import java.time.temporal.ChronoUnit;
//import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
//import io.jsonwebtoken.Jwts;  
//import io.jsonwebtoken.security.Keys;
import net.sourceforge.tess4j.*;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.textract.TextractClient;
import software.amazon.awssdk.services.textract.model.AnalyzeDocumentRequest;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;

import com.translate.ml.Model.Consumer;
import com.translate.ml.Model.ConsumerManager;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
//import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import software.amazon.awssdk.services.textract.model.*;
//import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
//import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
//import software.amazon.awssdk.regions.Region;
//import software.amazon.awssdk.services.s3.S3Client;
//import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@RestController
@RequestMapping("/consumer")
public class ConsumerController
{
	
@Autowired
ConsumerManager CM;

@Autowired
private JavaMailSender mailSender;

    private final WebClient webClient;

    public ConsumerController(WebClient.Builder webClientBuilder) 
    {
        this.webClient = webClientBuilder.baseUrl("http://127.0.0.1:5000").build();
        }

    @PostMapping("/translate")
    public ResponseEntity<?> translateText(@RequestBody Map<String, Object> request) {
        if (!request.containsKey("text") || !request.containsKey("srcLang") || !request.containsKey("destLang")) {
            return ResponseEntity.badRequest().body(Map.of("error", "Missing required fields"));
        }

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("text", request.get("text"));
        requestBody.put("src_lang", request.get("srcLang"));
        requestBody.put("dest_lang", request.get("destLang"));

        try {
            Map response = webClient.post()
                    .uri("/translate")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", "Translation service is unavailable: " + e.getMessage()));
        }
    }
    
 
    @PostMapping("/register")
    public String register(HttpServletRequest request,HttpServletResponse response,@RequestParam("profile_photo") MultipartFile imageFile)throws IOException {


        Consumer C = new Consumer(); // Create a new Consumer object

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String name = request.getParameter("fullname");
        String password = request.getParameter("password");
        String gender = request.getParameter("gender");
        String contactno = request.getParameter("contactno");
        String dob = request.getParameter("dob");
        String terms = request.getParameter("terms");
        String subscribe = request.getParameter("updates");

        Random random = new Random();
        Long userid = (long) (random.nextInt(9000) + 1000);
        int randomDigits = 100000 + random.nextInt(900000);

        String appPath = request.getServletContext().getRealPath(""); // Get the real path of the web application
        String folder = appPath + "profile/";
        String imageFileName = userid + "_image" + randomDigits + ".jpg";
        String filePath = folder + imageFileName;
        File file = new File(filePath);
        imageFile.transferTo(file);
        String profile_photo = "profile/" + imageFileName;
        
        C.setProfileurl(profile_photo);
        C.setUserid(userid);
        C.setUsername(username);
        C.setEmail(email);
        C.setName(name);
        C.setPassword(password);
        C.setGender(gender);
        C.setContactno(contactno);
        C.setDateOfBirth(dob);
        C.setUpdates(subscribe);
        C.setTerms(terms);
        C.setUserRole("user");
        C.setEmail_valid("false");

        String result =  CM.insertUser(C); 
        if ("redirectLogin".equals(result)) {
         int otp = 100000 + random.nextInt(900000); 
            HttpSession session = request.getSession();
            session.setAttribute("otp", otp);  // Store OTP in the session
            session.setAttribute("userid", userid);
            System.out.print("otp");
            System.out.println("userid");
            sendOtpEmail(email, otp);

            
            response.sendRedirect("/verify");  //here instead of this keep another file and then in that login link
            return null; 
        }
        else if ("alredyexist".equals(result)) 
        {
            response.sendRedirect("/login?error=exist");  
            return null;
        }
        else {
            return result;
        }    }
 



@PostMapping("/updateimage")
public String updateimage(HttpServletRequest request,HttpServletResponse response,@RequestParam("profileImage") MultipartFile imageFile)throws IOException {

  HttpSession session = request.getSession(false);
     if (session == null || session.getAttribute("cms") == null) {
         response.sendRedirect("sessionexpiry.html");
         return null;
     }

     Consumer user = (Consumer) session.getAttribute("cms");
     if (!"user".equals(user.getUserRole())) {
         response.sendRedirect("forbidden.html");
         return null;
     }
     
   String userid= user.getUserid().toString();

    Random random = new Random();
    int randomDigits = 100000 + random.nextInt(900000);

    String appPath = request.getServletContext().getRealPath(""); // Get the real path of the web application
    String folder = appPath + "profile/";
    String imageFileName = userid + "_image" + randomDigits + ".jpg";
    String filePath = folder + imageFileName;
    File file = new File(filePath);
    imageFile.transferTo(file);
    String profileImage = "profile/" + imageFileName;


    String result =  CM.updateImage(userid,profileImage); 
    if ("200".equals(result)) {
     user.setProfileurl(profileImage);
     session.setAttribute("cms", user);
        response.sendRedirect("/myprofile");  //here instead of this keep another file and then in that login link
        return null; 
    }
    else if ("404".equals(result)) 
    {
        response.sendRedirect("/myprofile?error=failed");  
        return null;
    }
    else {
        return result;
    }    }



    
    private void sendOtpEmail(String userEmail, int otp) {
        String subject = "Your OTP for Registration";
        String body = "Dear user, \n\nYour OTP for registration is: " + otp + "\n\nPlease use this OTP to verify your account.";

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true); // true for multipart message
            helper.setTo(userEmail);
            helper.setSubject(subject);
            helper.setText(body, false); 
            mailSender.send(message);

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }


    @PostMapping("/verify")
    public String verifyOtp(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        try {
            int otpSession = (int) session.getAttribute("otp");  // Retrieve OTP from session
            int enteredOtp = Integer.parseInt(request.getParameter("otp"));
            Long useridSession = (Long) session.getAttribute("userid");  // Retrieve UserID from session

            String verifystatus = "true";
            if (enteredOtp == otpSession) {
                String result = CM.verifyedotp(useridSession,verifystatus);  // Call the method to verify OTP and set status to true
                
                if ("200".equals(result)) {
                    response.sendRedirect("/login?msg=success");
                } else {
                    response.sendRedirect("/verify?error=OTP verification failed. Please try again.");
                }
            } else {
                response.sendRedirect("/verify?error=Invalid OTP entered.");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("/verify?error=Invalid OTP format.");
        } catch (Exception e) {
            response.sendRedirect("/verify?error=An unexpected error occurred.");
        }
        return null;
    }
//    
    
    

   

    @PostMapping("/login")
    public String login(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String first = request.getParameter("first");
        String password = request.getParameter("password");

        Consumer C = CM.loginUser(first, password);
        if (C != null) {
        	
        	 if ("false".equals(C.getEmail_valid())) {
                 HttpSession session = request.getSession();
                 int otp = 100000 + new Random().nextInt(900000); // Generate OTP
                 session.setAttribute("otp", otp);  // Store OTP in the session
                 session.setAttribute("userid", C.getUserid()); // Store user ID in the session

                 System.out.println("otp");
                 System.out.println("userid");

                 sendOtpEmail(C.getEmail(), otp);

                 response.sendRedirect("/verify");
                 return null;
             }

             HttpSession session = request.getSession();
             session.setAttribute("cms", C); // Store the Consumer object in session

             if ("user".equalsIgnoreCase(C.getUserRole())) {
                 response.sendRedirect("/myhome");  // Redirect to user home page
             } else if ("admin".equalsIgnoreCase(C.getUserRole())) {
                 response.sendRedirect("/adminhome");  // Redirect to admin home page
             }
             return null;
         } else {
             response.sendRedirect("/login?error=invalid");
             return null;
         }
    }
    

@PostMapping("/changepwd")
public String changepwd(HttpServletRequest request, HttpServletResponse response) throws IOException {
    HttpSession session = request.getSession();
    Consumer user = (Consumer) session.getAttribute("cms");
    
    String currentpwd = request.getParameter("currentpwd");
    String newpwd = request.getParameter("newpwd");
    
    if (user.getPassword().equals(currentpwd)) {
  	    if (currentpwd.equals(newpwd)) {
  	        response.sendRedirect("/changepwd?message=sa456464"); 
  	        return null;
  	    } else {
  	        String result = CM.changePassword(user.getUserid(), newpwd);

  	        if ("changed".equals(result)) {
  	        	user.setPassword(newpwd);
  	        	session.setAttribute("cms", user);
  	            response.sendRedirect("/changepwd?message=w3dhsur34s");
  	            return null;
  	        } else {
  	            return result;
  	        }
  	    }
  	} else {
  	    response.sendRedirect("/changepwd?message=failure");
  	    return null;
  	}
}


/*
 * @GetMapping("/open-camera") public ResponseEntity<String> openCamera() {
 * String htmlResponse = "<html><body>" + "<h2>Open Camera</h2>" +
 * "<input type='file' accept='image/*' capture='environment'>" +
 * "</body></html>"; return
 * ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(htmlResponse); }
 */


/*
 * @GetMapping("/open-camera") public ResponseEntity<String>
 * openCamera(HttpServletRequest request) { String publicIP = ""; String
 * serverUrl = "http://" + publicIP + ":" + request.getServerPort();
 * 
 * String htmlResponse = "<!DOCTYPE html>" + "<html><head>" +
 * "<meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'>"
 * + "</head><body>" + "<h2>Open Camera</h2>" +
 * "<form id='uploadForm' method='POST' action='" + serverUrl +
 * "/consumer/upload-image' enctype='multipart/form-data'>" +
 * "<input type='file' id='imageInput' name='imageFile' accept='image/*' capture='environment' required>"
 * + "<br><br>" + "<button type='submit'>Upload Photo</button>" + "</form>" +
 * "<script>" +
 * "document.getElementById('imageInput').addEventListener('change', function() {"
 * + "    document.getElementById('uploadForm').submit();" + "});" + "</script>"
 * + "</body></html>";
 * 
 * return ResponseEntity.ok() .contentType(MediaType.TEXT_HTML)
 * .body(htmlResponse); }
 * 
 * @PostMapping("/upload-image") public void
 * uploadImage(@RequestParam("imageFile") MultipartFile file, HttpSession
 * session, HttpServletResponse response) throws IOException { if
 * (!file.isEmpty()) { try { byte[] bytes = file.getBytes(); String base64Image
 * = Base64.getEncoder().encodeToString(bytes);
 * session.setAttribute("uploadedImage", "data:image/png;base64," +
 * base64Image); System.out.println("✅ Image stored in session: " +
 * session.getAttribute("uploadedImage")); } catch (IOException e) {
 * e.printStackTrace(); session.setAttribute("error", "Failed to upload image");
 * } } response.sendRedirect("/device"); } }
 */




} 

    
 
