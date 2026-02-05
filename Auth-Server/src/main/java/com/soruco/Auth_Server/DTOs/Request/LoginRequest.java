package com.soruco.Auth_Server.DTOs.Request;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
