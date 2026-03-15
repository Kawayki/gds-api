package com.csg.auth.model;

import lombok.Data;

@Data
public class AuthToken {
    private String accessToken;
    private String refreshToken;
    private String uid;
    private Long expiresIn;
}
