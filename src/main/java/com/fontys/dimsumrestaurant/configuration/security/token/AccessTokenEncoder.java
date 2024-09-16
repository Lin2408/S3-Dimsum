package com.fontys.dimsumrestaurant.configuration.security.token;

public interface AccessTokenEncoder {
    String encode(AccessToken accessToken);
}
