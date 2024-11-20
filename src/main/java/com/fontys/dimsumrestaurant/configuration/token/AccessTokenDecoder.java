package com.fontys.dimsumrestaurant.configuration.token;

public interface AccessTokenDecoder {
    AccessToken decode(String accessTokenEncoded);
}
