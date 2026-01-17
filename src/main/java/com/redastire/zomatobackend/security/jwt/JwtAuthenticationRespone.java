package com.redastire.zomatobackend.security.jwt;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtAuthenticationRespone {
    private String token;
}
