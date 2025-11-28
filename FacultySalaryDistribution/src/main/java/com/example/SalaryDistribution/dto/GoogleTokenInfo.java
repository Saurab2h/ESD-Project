package com.example.SalaryDistribution.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class GoogleTokenInfo {
    
    @JsonProperty("aud")
    private String aud;  // Audience (client ID)
    
    @JsonProperty("sub")
    private String sub;  // User ID
    
    @JsonProperty("email")
    private String email;
    
    @JsonProperty("email_verified")
    private String emailVerified;
    
    @JsonProperty("exp")
    private String exp;  // Expiration timestamp
    
    @JsonProperty("iss")
    private String iss;  // Issuer
    
    @JsonProperty("azp")
    private String azp;  // Authorized party
}
