package com.fontys.dimsumrestaurant.security.token;

public interface AccessTokenEncoder {
    String encode(AccessToken accessToken);
}
