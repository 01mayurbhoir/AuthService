package com.example.authservice.response;


import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JwtResponseDto
{

 private String accessToken;
 private String token;
 private String userId;
}
