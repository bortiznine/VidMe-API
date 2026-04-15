package com.vidme.demo.model.Response;

import lombok.Getter;
import lombok.Setter;

// This class will send back the JWT token
//if the username and password are correct
@Getter
@Setter
public class LoginResponse {

    private String JWT;

    public LoginResponse(String JWT) {
        this.JWT = JWT;
    }
}
