package org.alkodi.iotelectricitymonitor.controller;


import org.alkodi.iotelectricitymonitor.dto.LogInRequestDTO;
import org.alkodi.iotelectricitymonitor.dto.UserRegisterRequestDTO;
import org.alkodi.iotelectricitymonitor.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
    @Autowired
    UserService userService;

    @Autowired
    JwtEncoder jwtEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> register(@RequestBody LogInRequestDTO request){
        try{
            Map<String, Object> responseMap = new HashMap<>();
            Map<String,Object> userData = userService.userLogin(request);

            String role = userData.get("role").toString();
            Instant now = Instant.now();

            JwtClaimsSet claims = JwtClaimsSet.builder()
                    .subject(userData.get("user_id").toString())
                    .issuedAt(now)
                    .expiresAt(now.plus(15, ChronoUnit.MINUTES))
                    .claim("role", role)
                    .build();

            JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

            String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();


            responseMap.put("success",true);
            responseMap.put("role",role);
            responseMap.put("user",userData.get("user_id").toString());
            responseMap.put("token",token);
            responseMap.put("message","Login Successful");
            return ResponseEntity.ok(responseMap);
        }catch(Exception e){
            Map<String, Object> responseMap = new HashMap<>();
            responseMap.put("success",false);
            responseMap.put("message","Login Unsuccessful due to"+e.getMessage());
            return ResponseEntity.badRequest().body(responseMap);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRegisterRequestDTO request){
        try{
            Map<String, Object> responseMap = new HashMap<>();
            userService.userRegister(request);
            responseMap.put("success",true);
            responseMap.put("message","User register Successful");
            return ResponseEntity.ok(responseMap);
        }catch(Exception e){
            Map<String, Object> responseMap = new HashMap<>();
            responseMap.put("success",false);
            responseMap.put("message","User register Unsuccessful due to"+e.getMessage());
            return ResponseEntity.badRequest().body(responseMap);
        }
    }
}
