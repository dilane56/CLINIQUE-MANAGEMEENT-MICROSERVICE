package com.clinique.user.dto.auth;

import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private UserDTO user;
}
