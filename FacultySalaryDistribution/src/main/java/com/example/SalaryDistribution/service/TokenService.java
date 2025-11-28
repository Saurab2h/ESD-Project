package com.example.SalaryDistribution.service;

import com.example.SalaryDistribution.dto.GoogleTokenInfo;
import com.example.SalaryDistribution.dto.GoogleTokenResponse;
import com.example.SalaryDistribution.dto.GoogleUserInfo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
public class TokenService {

    @Value("${oauth.google.client-id}")
    private String clientId;

    @Value("${oauth.google.client-secret}")
    private String clientSecret;

    @Value("${oauth.google.redirect-uri}")
    private String redirectUri;

    @Value("${oauth.google.token-uri}")
    private String tokenUri;

    @Value("${oauth.google.user-info-uri}")
    private String userInfoUri;

    @Value("${oauth.google.tokeninfo-uri}")
    private String tokenInfoUri;

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Exchange authorization code for access token, ID token, and refresh token
     */
    public GoogleTokenResponse exchangeCodeForTokens(String authorizationCode) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
            params.add("code", authorizationCode);
            params.add("client_id", clientId);
            params.add("client_secret", clientSecret);
            params.add("redirect_uri", redirectUri);
            params.add("grant_type", "authorization_code");

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(params, headers);

            ResponseEntity<GoogleTokenResponse> response = restTemplate.postForEntity(
                    tokenUri,
                    request,
                    GoogleTokenResponse.class
            );

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                return response.getBody();
            } else {
                throw new RuntimeException("Failed to exchange authorization code for tokens");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error exchanging authorization code: " + e.getMessage(), e);
        }
    }

    /**
     * Validate Google ID token by calling Google's tokeninfo endpoint
     */
    public GoogleTokenInfo validateGoogleIdToken(String idToken) {
        try {
            String url = tokenInfoUri + "?id_token=" + idToken;
            
            ResponseEntity<GoogleTokenInfo> response = restTemplate.getForEntity(
                    url,
                    GoogleTokenInfo.class
            );

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                GoogleTokenInfo tokenInfo = response.getBody();
                
                // Verify the token is for our application
                if (!clientId.equals(tokenInfo.getAud())) {
                    throw new RuntimeException("Token audience mismatch");
                }
                
                return tokenInfo;
            } else {
                throw new RuntimeException("Invalid ID token");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error validating ID token: " + e.getMessage(), e);
        }
    }

    /**
     * Validate Google access token by calling Google's tokeninfo endpoint
     */
    public GoogleTokenInfo validateGoogleAccessToken(String accessToken) {
        try {
            String url = tokenInfoUri + "?access_token=" + accessToken;
            
            ResponseEntity<GoogleTokenInfo> response = restTemplate.getForEntity(
                    url,
                    GoogleTokenInfo.class
            );

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                return response.getBody();
            } else {
                throw new RuntimeException("Invalid access token");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error validating access token: " + e.getMessage(), e);
        }
    }

    /**
     * Get user information from Google using access token
     */
    public GoogleUserInfo getUserInfoFromGoogle(String accessToken) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(accessToken);
            
            HttpEntity<String> entity = new HttpEntity<>(headers);
            
            ResponseEntity<GoogleUserInfo> response = restTemplate.exchange(
                    userInfoUri,
                    HttpMethod.GET,
                    entity,
                    GoogleUserInfo.class
            );

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                return response.getBody();
            } else {
                throw new RuntimeException("Failed to get user info from Google");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error getting user info: " + e.getMessage(), e);
        }
    }

    /**
     * Refresh access token using refresh token
     */
    public GoogleTokenResponse refreshAccessToken(String refreshToken) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
            params.add("client_id", clientId);
            params.add("client_secret", clientSecret);
            params.add("refresh_token", refreshToken);
            params.add("grant_type", "refresh_token");

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(params, headers);

            ResponseEntity<GoogleTokenResponse> response = restTemplate.postForEntity(
                    tokenUri,
                    request,
                    GoogleTokenResponse.class
            );

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                return response.getBody();
            } else {
                throw new RuntimeException("Failed to refresh access token");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error refreshing access token: " + e.getMessage(), e);
        }
    }
}
