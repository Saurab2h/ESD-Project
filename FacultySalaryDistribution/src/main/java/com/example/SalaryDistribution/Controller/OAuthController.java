package com.example.SalaryDistribution.Controller;

import com.example.SalaryDistribution.dto.GoogleTokenResponse;
import com.example.SalaryDistribution.dto.GoogleUserInfo;
import com.example.SalaryDistribution.dto.LoginResponse;
import com.example.SalaryDistribution.service.AuthService;
import com.example.SalaryDistribution.service.TokenService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/oauth2")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class OAuthController {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private AuthService authService;

    @Value("${oauth.google.client-id}")
    private String clientId;

    @Value("${oauth.google.redirect-uri}")
    private String redirectUri;

    @Value("${oauth.google.authorization-uri}")
    private String authorizationUri;

    @Value("${oauth.google.scope}")
    private String scope;

    /**
     * Step 1: Redirect user to Google OAuth login page
     */
    @GetMapping("/login")
    public void login(HttpServletResponse response) throws IOException {
        // Build Google OAuth authorization URL
        String authUrl = UriComponentsBuilder.fromUriString(authorizationUri)
                .queryParam("client_id", clientId)
                .queryParam("redirect_uri", redirectUri)
                .queryParam("response_type", "code")
                .queryParam("scope", scope)
                .queryParam("access_type", "offline")  // Request refresh token
                .queryParam("prompt", "consent")       // Force consent to get refresh token
                .build()
                .toUriString();

        // Redirect to Google
        response.sendRedirect(authUrl);
    }

    /**
     * Step 2: Handle OAuth callback from Google
     */
    @GetMapping("/callback")
    public void callback(
            @RequestParam("code") String code,
            HttpServletResponse response,
            HttpSession session
    ) throws IOException {
        try {
            // Exchange authorization code for tokens
            GoogleTokenResponse tokenResponse = tokenService.exchangeCodeForTokens(code);

            // Store tokens in session
            session.setAttribute("access_token", tokenResponse.getAccessToken());
            session.setAttribute("id_token", tokenResponse.getIdToken());
            
            if (tokenResponse.getRefreshToken() != null) {
                session.setAttribute("refresh_token", tokenResponse.getRefreshToken());
            }

            // Get user info from Google
            GoogleUserInfo userInfo = tokenService.getUserInfoFromGoogle(tokenResponse.getAccessToken());

            // Process OAuth login (create/update Staff, generate JWT)
            LoginResponse loginResponse = authService.handleOAuthLogin(userInfo);

            // Store ID token in HTTP-only cookie
            Cookie idTokenCookie = new Cookie("google_id_token", tokenResponse.getIdToken());
            idTokenCookie.setHttpOnly(true);
            idTokenCookie.setPath("/");
            idTokenCookie.setMaxAge(3600); // 1 hour
            idTokenCookie.setSecure(false); // Set to true in production with HTTPS
            response.addCookie(idTokenCookie);

            // Also store JWT token in cookie for frontend
            Cookie jwtCookie = new Cookie("jwt_token", loginResponse.getAccessToken());
            jwtCookie.setHttpOnly(false); // Frontend needs to read this
            jwtCookie.setPath("/");
            jwtCookie.setMaxAge(3600);
            jwtCookie.setSecure(false);
            response.addCookie(jwtCookie);

            // Redirect to frontend with user info as query params
            String frontendUrl = UriComponentsBuilder.fromUriString("http://localhost:3000")
                    .queryParam("oauth_success", "true")
                    .queryParam("name", URLEncoder.encode(loginResponse.getName(), StandardCharsets.UTF_8))
                    .queryParam("department", URLEncoder.encode(loginResponse.getDepartment(), StandardCharsets.UTF_8))
                    .build()
                    .toUriString();

            response.sendRedirect(frontendUrl);

        } catch (Exception e) {
            // Redirect to frontend with error
            String errorUrl = "http://localhost:3000?oauth_error=" + 
                    URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);
            response.sendRedirect(errorUrl);
        }
    }

    /**
     * Sign out - clear session and cookies
     */
    @PostMapping("/signout")
    public ResponseEntity<String> signout(HttpServletResponse response, HttpSession session) {
        // Invalidate session
        session.invalidate();

        // Clear ID token cookie
        Cookie idTokenCookie = new Cookie("google_id_token", null);
        idTokenCookie.setHttpOnly(true);
        idTokenCookie.setPath("/");
        idTokenCookie.setMaxAge(0);
        response.addCookie(idTokenCookie);

        // Clear JWT cookie
        Cookie jwtCookie = new Cookie("jwt_token", null);
        jwtCookie.setPath("/");
        jwtCookie.setMaxAge(0);
        response.addCookie(jwtCookie);

        return ResponseEntity.ok("Signed out successfully");
    }

    /**
     * Get current OAuth session info (for debugging)
     */
    @GetMapping("/session-info")
    public ResponseEntity<Object> getSessionInfo(HttpSession session) {
        return ResponseEntity.ok(new Object() {
            public final boolean hasAccessToken = session.getAttribute("access_token") != null;
            public final boolean hasIdToken = session.getAttribute("id_token") != null;
            public final boolean hasRefreshToken = session.getAttribute("refresh_token") != null;
        });
    }
}
