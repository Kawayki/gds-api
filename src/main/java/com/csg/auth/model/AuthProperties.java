package com.csg.auth.model;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(
        prefix = "auth"
)
public class AuthProperties {
    private boolean enable;
    private String clientId;
    private String nameSpace;
    private String secretKey;
    private String sm4;
    private String sm2;
    private String host;
    private String authUrl;
    private String logoutUrl;
    private String tokenUrl;
    private String getUserUrl;
    private String redirectUrl;
}
