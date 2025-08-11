package com.translate.ml.Controller;

import com.translate.ml.Model.Consumer;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/google-login")
public class GoogleAuthController {

    private static final String CLIENT_ID = "182833064897-15b9inhccj36ri7j34tjkq0ckh4igiq4.apps.googleusercontent.com";

    @PostMapping
    public Map<String, Object> googleLogin(@RequestBody Map<String, String> request, HttpSession session) {
        String idTokenString = request.get("token");

        try {
            GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(
                    new NetHttpTransport(), new JacksonFactory())
                    .setAudience(Collections.singletonList(CLIENT_ID))
                    .build();

            GoogleIdToken idToken = verifier.verify(idTokenString);

            if (idToken != null) {
                GoogleIdToken.Payload payload = idToken.getPayload();

                String email = payload.getEmail();
                String name = (String) payload.get("name");
                String pictureUrl = (String) payload.get("picture");

                // Download and store image locally (optional)
                // For now, just use the URL
                Consumer consumer = new Consumer();
                consumer.setEmail(email);
                consumer.setName(name);
                consumer.setProfileurl(pictureUrl); // Keep URL for now
                consumer.setUserRole("user");

                session.setAttribute("cms", consumer);

                return Map.of("success", true, "email", email, "name", name, "picture", pictureUrl);
            } else {
                return Map.of("success", false, "message", "Invalid ID Token");
            }
        } catch (GeneralSecurityException | IOException e) {
            return Map.of("success", false, "message", "Token verification failed");
        }
    }

    // ✅ Get user session details
    @GetMapping("/session")
    public Map<String, Object> getSession(HttpSession session) {
        Consumer consumer = (Consumer) session.getAttribute("cms");

        if (consumer != null) {
            return Map.of(
                    "loggedIn", true,
                    "email", consumer.getEmail(),
                    "name", consumer.getName(),
                    "picture", consumer.getProfileurl()
            );
        } else {
            return Map.of("loggedIn", false, "message", "No active session");
        }
    }

    // ✅ Logout endpoint
    @PostMapping("/logout")
    public Map<String, Object> logout(HttpSession session) {
        session.invalidate(); // ✅ Clear session
        return Map.of("success", true, "message", "Logged out successfully");
    }
}
