package com.fontys.dimsumrestaurant.configuration.token;

public interface AccessTokenEncoder {
    String encode(AccessToken accessToken);
}
